package com.rutik.inventory_management.inventory;

import com.rutik.inventory_management.audit.AuditActionType;
import com.rutik.inventory_management.audit.InventoryAuditRequest;
import com.rutik.inventory_management.audit.InventoryAuditService;
import com.rutik.inventory_management.inventory.exception.*;
import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.item.ItemService;
import com.rutik.inventory_management.warehouse.Shelf;
import com.rutik.inventory_management.warehouse.ShelfService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class InventoryService {
    private final InventoryRepo repo;
    private final ItemService itemService;
    private final ShelfService shelfService;
    private final InventoryAuditService inventoryAuditService;

    @Transactional
    public InventoryResponse add(InventoryRequest request) {
        ensureInventoryNotExists(request);
        Item item = itemService.getEntityById(request.itemId());
        Shelf shelf = shelfService.getEntityById(request.shelfId());
        ensureShelfHasEnoughSpace(request, shelf);

        Inventory inventory = repo.save(
                new Inventory(shelf, item, request.itemQuantity())
        );

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        AuditActionType.INVENTORY_ADDED,
                        0L,
                        request.itemQuantity()
                )
        );

        return toInventoryResponse(inventory);
    }

    public InventoryResponse get(Long id){
        Inventory inventory = getEntityById(id);
        return toInventoryResponse(inventory);
    }

    @Transactional
    public InventoryResponse addStock(Long id,Long newQuantity){
        Inventory inventory = getEntityById(id);
        // fetch the current quantity on the shelf on which item is currently sitting
        long oldQuantity = getAcquiredSpaceOnShelf(inventory.getShelf().getId());

        //check if capacity exceeds
        if(oldQuantity + newQuantity > inventory.getShelf().getMaxCapacity()){
            throw new CapacityExceededException("Not enough space for new quantity");
        }
        // if new stock fits in capacity then update item quantity -> on inventory + newly requested
        long oldItemQuantity = inventory.getQuantity();
        long newItemQuantity = oldItemQuantity+newQuantity;
        inventory.setQuantity(newItemQuantity); //dirty checking auto saves it

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        AuditActionType.STOCK_ADDED,
                        oldItemQuantity,
                        newItemQuantity
                )
        );

        return toInventoryResponse(inventory);
    }

    @Transactional
    public InventoryResponse removeStock(Long id,Long removingQuantity){
        Inventory inventory = getEntityById(id);

        // if new stock fits in capacity then update item quantity -> on inventory + newly requested
        long oldItemQuantity = inventory.getQuantity();
        long newItemQuantity = oldItemQuantity-removingQuantity;
        if(newItemQuantity < 0){
            throw new CapacityUnderFlowException("quantity cannot be less than zero");
        }
        inventory.setQuantity(newItemQuantity); //dirty checking auto saves it

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        AuditActionType.STOCK_REMOVED,
                        oldItemQuantity,
                        newItemQuantity
                )
        );

        return toInventoryResponse(inventory);
    }

    @Transactional
    public void delete(Long id){
        //for delete the stock must be zero

        Inventory inventory = getEntityById(id);
        if(inventory.getQuantity() > 0){
            throw new StockExistsException("Stock still present : "+inventory.getQuantity());
        }

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        AuditActionType.INVENTORY_REMOVED,
                        0L,
                        0L
                )
        );
        repo.delete(inventory);
    }

    public Page<InventoryResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toInventoryResponse);
    }

    private InventoryResponse toInventoryResponse(Inventory inventory){
        return new InventoryResponse(
                inventory.getId(),
                inventory.getShelf().getWarehouse().getId(),
                inventory.getShelf().getWarehouse().getName(),
                inventory.getShelf().getWarehouse().getCode(),
                inventory.getShelf().getId(),
                inventory.getShelf().getName(),
                inventory.getItem().getId(),
                inventory.getItem().getSku(),
                inventory.getItem().getName(),
                inventory.getQuantity(),
                inventory.getItem().getSubCategory().getId(),
                inventory.getItem().getSubCategory().getName(),
                inventory.getItem().getSupplier().getId(),
                inventory.getItem().getSupplier().getName()
        );
    }

    public Inventory getEntityById(Long id){
        return repo.findById(id)
                .orElseThrow( () -> new InventoryNotFoundException("No inventory found with id"+id)
        );
    }
    //do we need transactional here?
    private long getAcquiredSpaceOnShelf(Long id){
        return repo.findByShelf_Id(id)
                .stream()
                .mapToLong(Inventory::getQuantity)
                .sum();
    }

    // for item service
    public List<Inventory> getEntityByItemId(Long itemId){
        return repo.findAllByItemId(itemId);
    }

    private void ensureInventoryNotExists(InventoryRequest request){
        if(repo.existsByItem_IdAndShelf_Id(request.itemId(), request.shelfId())){
            throw new InventoryAlreadyExistsException("Inventory found with shelf id :"+request.shelfId()+", Item id :"+request.itemId());
        }
    }

    private void ensureShelfHasEnoughSpace(InventoryRequest request, Shelf shelf){
        long shelfCapacity = shelf.getMaxCapacity();
        long currentQuantityOnShelf = getAcquiredSpaceOnShelf(shelf.getId());
        long newRequestedQuantity = request.itemQuantity();

        if(currentQuantityOnShelf + newRequestedQuantity > shelfCapacity){
            throw new CapacityExceededException("Not have enough space for new quantity");
        }
    }
}