package com.rutik.inventory_management.inventory;

import com.rutik.inventory_management.audit.AuditActionType;
import com.rutik.inventory_management.audit.InventoryAuditRequest;
import com.rutik.inventory_management.audit.InventoryAuditService;
import com.rutik.inventory_management.inventory.exception.CapacityExceededException;
import com.rutik.inventory_management.inventory.exception.InventoryNotFoundException;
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
import java.util.Objects;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class InventoryService {
    private final InventoryRepo repo;
    private final ItemService itemService;
    private final ShelfService shelfService;
    private final InventoryAuditService inventoryAuditService;

    @Transactional //ensures all or nothing, something goes wrong entire transaction get roll back
    public InventoryResponse add(InventoryRequest request) {

        Item item = itemService.getEntityById(request.itemId());
        Shelf shelf = shelfService.getEntityById(request.shelfId());

        List<Inventory> currentInventory = repo.findByShelf_Id(request.shelfId());

        // overall space taken on shelf
        Long currentAcquiredSpace  = currentInventory.stream()
                .mapToLong(Inventory::getQuantity)
                .sum();
        // checking if new space overflows
        long newAcquiredSpace = currentAcquiredSpace+request.itemQuantity();
        if( newAcquiredSpace > shelf.getMaxCapacity()){
            throw new CapacityExceededException("Not enough space for new quantity");
        }

        //get the item quantity
        long currentItemQuantity  = currentInventory.stream()
                .filter(i -> Objects.equals(i.getItem().getId(),request.itemId()))
                .mapToLong(Inventory::getQuantity)
                .findFirst()
                .orElse(0);
        //finding current inventory to update or create new if not exist
        Inventory inventory = currentInventory.stream()
                .filter(e -> Objects.equals(e.getItem().getId(), request.itemId()))
                .findFirst()
                .orElseGet( () -> {
                    Inventory i = new Inventory();
                    i.setItem(item);
                    i.setShelf(shelf);
                    i.setQuantity(0L);
                    return i;
                });
        //updating quantity
        inventory.setQuantity(currentItemQuantity+request.itemQuantity());

        inventory = repo.save(inventory);

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                    "admin",
                    inventory,
                    shelf,item,
                    AuditActionType.STOCK_ADDED,
                    currentAcquiredSpace,
                    newAcquiredSpace
                )
        );

        return toInventoryResponse(inventory);
    }

    public InventoryResponse get(Long id){
        Inventory inventory = getEntityById(id);
        return toInventoryResponse(inventory);
    }

    @Transactional
    public InventoryResponse update(Long id,InventoryRequest request){
        Inventory inventory = getEntityById(id);

        //fetching early for audit purpose
        Long oldQuantity = inventory.getQuantity();

        //fetching fields
        Shelf shelf = shelfService.getShelfReference(request.shelfId());
        Item item = itemService.getItemReference(request.itemId());
        //check for capacity
        if(request.itemQuantity() >= shelf.getMaxCapacity()){
            throw new CapacityExceededException("Not enough space for new quantity");
        }

        //setting fields
        inventory.setItem(itemService.getItemReference(request.itemId()));
        inventory.setShelf(shelfService.getShelfReference(request.shelfId()));
        inventory.setQuantity(request.itemQuantity());
        repo.save(inventory);

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        shelf,
                        item,
                        AuditActionType.STOCK_MODIFIED,
                        oldQuantity,
                        request.itemQuantity()
                )
        );

        return toInventoryResponse(inventory);
    }

    @Transactional
    public void delete(Long id){
        Inventory inventory = getEntityById(id);

        inventoryAuditService.createSnapshot(
                new InventoryAuditRequest(
                        "ADMIN",
                        inventory,
                        inventory.getShelf(),
                        inventory.getItem(),
                        AuditActionType.STOCK_REMOVED,
                        inventory.getQuantity(),
                        inventory.getQuantity()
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
                inventory.getShelf().getId(),
                inventory.getShelf().getName(),
                inventory.getItem().getId(),
                inventory.getItem().getSku(),
                inventory.getItem().getName(),
                inventory.getQuantity(),
                inventory.getItem().getCategory().getId(),
                inventory.getItem().getCategory().getName(),
                inventory.getItem().getSupplier().getId(),
                inventory.getItem().getSupplier().getName()
        );
    }

    public Inventory getEntityById(Long id){
        return repo.findById(id)
                .orElseThrow( () -> new InventoryNotFoundException("No inventory found with id"+id)
        );
    }
}