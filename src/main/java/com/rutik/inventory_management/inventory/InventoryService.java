package com.rutik.inventory_management.inventory;

import com.rutik.inventory_management.inventory.exception.CapacityExceededException;
import com.rutik.inventory_management.inventory.exception.InventoryNotFoundException;
import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.item.ItemResponse;
import com.rutik.inventory_management.item.ItemService;
import com.rutik.inventory_management.shelf.Shelf;
import com.rutik.inventory_management.shelf.ShelfService;
import com.rutik.inventory_management.shelf.dto.ShelfResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class InventoryService {
    private final InventoryRepo inventoryRepo;
    private final ItemService itemService;
    private final ShelfService shelfService;

    InventoryService(InventoryRepo inventoryRepo, ItemService itemService, ShelfService shelfService){
        this.inventoryRepo = inventoryRepo;
        this.itemService= itemService;
        this.shelfService = shelfService;
    }

    @Transactional //ensures all or nothing, something goes wrong entire transaction get roll back
    public void add(InventoryRequest request) {

        Item item = itemService.getItemReference(request.itemId());
        Shelf shelf = shelfService.getShelfReference(request.shelfId());

        List<Inventory> currentInventory = inventoryRepo.findByShelf_id(request.shelfId());

        int currentAcquiredSpace  = currentInventory.stream()
                .mapToInt(Inventory::getItemQuantity)
                .sum();

        if( currentAcquiredSpace+request.itemQuantity() > shelf.getMaxCapacity()){
            throw new CapacityExceededException("Not enough space for new quantity");
        }

        //get the item quantity
        int currentItemQuantity  = currentInventory.stream()
                .filter(i -> Objects.equals(i.getItem().getId(),request.itemId()))
                .mapToInt(Inventory::getItemQuantity)
                .findFirst()
                .orElse(0);

        Inventory inventory = currentInventory.stream()
                .filter(e -> Objects.equals(e.getItem().getId(), request.itemId()))
                .findFirst()
                .orElseGet( () -> {
                    Inventory i = new Inventory();
                    i.setItem(item);
                    i.setShelf(shelf);
                    i.setItemQuantity(0);
                    return i;
                });

        inventory.setItemQuantity(currentItemQuantity+request.itemQuantity());

        inventoryRepo.save(inventory);
    }

    public InventoryResponse get(int id){
        Inventory inventory = inventoryRepo.findById(id).orElseThrow( () ->
                new InventoryNotFoundException("No inventory found with id : "+id)
        );
        return toInventoryResponse(inventory);
    }

    public void set(int id,InventoryRequest request){
        Inventory inventory = inventoryRepo.findById(id).orElseThrow( () ->
                new InventoryNotFoundException("No inventory found with id"+id)
        );

        ItemResponse itemResponse = itemService.getById(request.itemId());
        Item newItem = new Item();
        newItem.setName(itemResponse.name());
        newItem.setCategory(itemResponse.category());
        newItem.setId(itemResponse.id());
        newItem.setPrice(itemResponse.price());

        inventory.setItem(newItem);

        ShelfResponse shelfResponse = shelfService.getById(id);
        Shelf existingShelf = new Shelf();
        existingShelf.setId(shelfResponse.id());
        existingShelf.setShelfName(shelfResponse.name());
        existingShelf.setMaxCapacity(shelfResponse.maxCapacity());

        inventory.setShelf(existingShelf);

    }
    public void delete(int id){
        inventoryRepo.deleteById(id);
    }

    public List<InventoryResponse> getAll(){
        return inventoryRepo.findAll().stream()
                .map(this::toInventoryResponse)
                .toList();
    }

    private InventoryResponse toInventoryResponse(Inventory inventory){
        return new InventoryResponse(
              inventory.getInventoryId(),
              inventory.getShelf().getId(),
              inventory.getShelf().getShelfName(),
              inventory.getItem().getId(),
              inventory.getItem().getSku(),
              inventory.getItem().getName(),
              inventory.getItemQuantity()
        );
    }
}