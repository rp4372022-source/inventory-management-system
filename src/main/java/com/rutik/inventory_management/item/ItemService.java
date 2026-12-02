package com.rutik.inventory_management.item;

import com.rutik.inventory_management.exception.ItemException;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepo repo;

    public ItemService(ItemRepo itemRepo){
        repo = itemRepo;
    }

    public ItemResponse add(ItemRequest itemRequestDTO){
        return toItemResponse(repo.save(toItem(itemRequestDTO)));
    }

    public ItemResponse getById(Integer id){
        Item item = repo.findById(id).orElseThrow(
                () -> new ItemException("No item found with id : " + id)
        );

        return toItemResponse(item);
    }

    public List<ItemResponse> getAll(){
        return repo.findAll()
                .stream()
//                .map(item -> toItemResponse(item))
                .map(this::toItemResponse)
                .toList();
    }

    public void update(long id, ItemRequest itemReq){
        //fetch existing item
        Item existingItem = repo.getItemById(id);

        if(existingItem == null){
            throw new ItemNotFoundException("No item found with id : "+id);
        }

        //updating parameters
        existingItem.setName(itemReq.name());
        existingItem.setCategory(itemReq.category());
        existingItem.setPrice(itemReq.price());
        existingItem.setSku(itemReq.sku());

        //saving updated item to repo
        repo.save(existingItem);
    }

    public void deleteById(int id){
        //check if item exists
        if(!repo.existsById(id)){
            throw new ItemNotFoundException("No item found with id : "+id);
        }
        //delete safely
        repo.deleteById(id);
    }

    // helper method to convert item req to item
    public Item toItem(ItemRequest itemRequestDTO){
        return new Item(
                itemRequestDTO.name(),
                itemRequestDTO.category(),
                itemRequestDTO.price(),
                itemRequestDTO.sku()
        );
    }

    // helper method to convert item to response
    private ItemResponse toItemResponse(Item item){
        return new ItemResponse(
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getPrice(),
                item.getSku()
        );
    }

    public Item getItemReference(int id){
        if(!repo.existsById(id)){
            throw new ItemNotFoundException("No item found with id : "+id);
        }
        return repo.getReferenceById(id);
    }
}
