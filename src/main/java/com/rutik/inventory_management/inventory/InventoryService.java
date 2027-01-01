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
        ensureShelfHasEnoughSpace(request.itemQuantity(), shelf);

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

        ensureShelfHasEnoughSpace(newQuantity, inventory.getShelf());
        long oldInventoryQuantity = inventory.getQuantity();
        addNewQuantityToInventory(newQuantity, inventory);

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        AuditActionType.STOCK_ADDED,
                        oldInventoryQuantity,
                        newQuantity
                )
        );

        return toInventoryResponse(inventory);
    }

    @Transactional
    public InventoryResponse removeStock(Long id,Long removingQuantity){
        Inventory inventory = getEntityById(id);

        ensureStockDoesNotGoNegative(removingQuantity, inventory);
        long oldQuantity = inventory.getQuantity();
        inventory.setQuantity( oldQuantity - removingQuantity);

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        AuditActionType.STOCK_REMOVED,
                        oldQuantity,
                        oldQuantity - removingQuantity
                )
        );

        return toInventoryResponse(inventory);
    }

    @Transactional
    public void delete(Long id){
        Inventory inventory = getEntityById(id);
        ensureInventoryQuantityIsEqualToZero(inventory);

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

    private long getAcquiredSpaceOnShelf(Long id){
        return repo.findByShelf_Id(id)
                .stream()
                .mapToLong(Inventory::getQuantity)
                .sum();
    }

    private void ensureInventoryNotExists(InventoryRequest request){
        if(repo.existsByItem_IdAndShelf_Id(request.itemId(), request.shelfId())){
            throw new InventoryAlreadyExistsException("Inventory found with shelf id :"+request.shelfId()+", Item id :"+request.itemId());
        }
    }

    private void ensureShelfHasEnoughSpace(long newQuantity, Shelf shelf){
        long shelfCapacity = shelf.getMaxCapacity();
        long currentQuantityOnShelf = getAcquiredSpaceOnShelf(shelf.getId());

        if(currentQuantityOnShelf + newQuantity > shelfCapacity){
            throw new CapacityExceededException("Not have enough space for new quantity");
        }
    }

    private void addNewQuantityToInventory(long newQuantity, Inventory inventory){
        inventory.setQuantity(
                inventory.getQuantity() + newQuantity
        );
    }

    private void ensureStockDoesNotGoNegative(long removingQuantity, Inventory inventory){
        if(inventory.getQuantity() - removingQuantity < 0){
            throw new CapacityUnderFlowException("quantity cannot be less than zero");
        }
    }

    private void ensureInventoryQuantityIsEqualToZero(Inventory inventory){
        if(inventory.getQuantity() > 0){
            throw new StockExistsException("Stock still present : "+inventory.getQuantity());
        }
    }
}