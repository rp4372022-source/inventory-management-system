package com.rutik.inventory_management.inventory;

import com.rutik.inventory_management.audit.ActionAuditType;
import com.rutik.inventory_management.audit.InventoryAuditService;
import com.rutik.inventory_management.inventory.exception.CapacityExceededException;
import com.rutik.inventory_management.inventory.exception.InventoryNotFoundException;
import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.item.ItemService;
import com.rutik.inventory_management.warehouse.Shelf;
import com.rutik.inventory_management.warehouse.ShelfService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class InventoryService {
    private final InventoryRepo inventoryRepo;
    private final ItemService itemService;
    private final ShelfService shelfService;
    private final InventoryAuditService inventoryAuditService;

    InventoryService(InventoryRepo inventoryRepo, ItemService itemService, ShelfService shelfService, InventoryAuditService inventoryAuditService){
        this.inventoryRepo = inventoryRepo;
        this.itemService= itemService;
        this.shelfService = shelfService;
        this.inventoryAuditService = inventoryAuditService;
    }

    @Transactional //ensures all or nothing, something goes wrong entire transaction get roll back
    public void add(InventoryRequest request) {

        Item item = itemService.getItemReference(request.itemId());
        Shelf shelf = shelfService.getShelfReference(request.shelfId());

        List<Inventory> currentInventory = inventoryRepo.findByShelf_Id(request.shelfId());

        // overall space taken on shelf
        int currentAcquiredSpace  = currentInventory.stream()
                .mapToInt(Inventory::getQuantity)
                .sum();
        // checking if new space overflows
        int newAcquiredSpace = currentAcquiredSpace+request.itemQuantity();
        if( newAcquiredSpace > shelf.getMaxCapacity()){
            throw new CapacityExceededException("Not enough space for new quantity");
        }

        //get the item quantity
        int currentItemQuantity  = currentInventory.stream()
                .filter(i -> Objects.equals(i.getItem().getId(),request.itemId()))
                .mapToInt(Inventory::getQuantity)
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
                    i.setQuantity(0);
                    return i;
                });
        //updating quantity
        inventory.setQuantity(currentItemQuantity+request.itemQuantity());

        inventoryRepo.save(inventory);
        inventoryAuditService.createSnapShot(
                "admin",
                inventory,
                shelf,item,
                ActionAuditType.STOCK_ADDED,
                (long)currentAcquiredSpace,
                (long)newAcquiredSpace
        );
    }

    public InventoryResponse get(Long id){
        Inventory inventory = inventoryRepo.findById(id).orElseThrow( () ->
                new InventoryNotFoundException("No inventory found with id : "+id)
        );
        return toInventoryResponse(inventory);
    }

    @Transactional
    public void update(Long id,InventoryRequest request){
        Inventory inventory = inventoryRepo.findById(id).orElseThrow( () ->
                new InventoryNotFoundException("No inventory found with id"+id)
        );
        //fetching early for audit purpose
        int oldQuantity = inventory.getQuantity();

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
        inventoryRepo.save(inventory);
        inventoryAuditService.createSnapShot("ADMIN",inventory,shelf, item, ActionAuditType.STOCK_MODIFIED, (long)oldQuantity, (long)request.itemQuantity());
    }
    public void delete(Long id){
        inventoryRepo.deleteById(id);
    }

    public List<InventoryResponse> getAll(){
        return inventoryRepo.findAll().stream()
                .map(this::toInventoryResponse)
                .toList();
    }

    private InventoryResponse toInventoryResponse(Inventory inventory){
        return new InventoryResponse(
                inventory.getId(),
                inventory.getShelf().getId(),
                inventory.getShelf().getName(),
                inventory.getItem().getId(),
                inventory.getItem().getSku(),
                inventory.getItem().getName(),
                inventory.getQuantity(),
                inventory.getItem().getCategory().getId(),
                inventory.getItem().getCategory().getName()
        );
    }
}