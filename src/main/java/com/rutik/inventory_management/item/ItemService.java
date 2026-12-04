package com.rutik.inventory_management.item;

import com.rutik.inventory_management.category.CategoryService;
import com.rutik.inventory_management.exception.ItemException;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepo repo;
    private final CategoryService categoryService;

    public ItemService(ItemRepo itemRepo, CategoryService categoryService){
        repo = itemRepo;
        this.categoryService = categoryService;
    }

    public ItemResponse add(ItemRequest request){
        return toItemResponse(repo.save(toItem(request)));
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
                .map(this::toItemResponse)
                .toList();
    }

    public void update(Integer id, ItemRequest itemReq){
        //fetch existing item
        Item existingItem = repo.findById(id).orElseThrow(
                () -> new ItemNotFoundException("No item found with id : "+id)
        );

        //updating parameters
        existingItem.setName(itemReq.name());
        existingItem.setCategory(categoryService.getReference(itemReq.categoryId()));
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
    public Item toItem(ItemRequest request){
        return new Item(
                request.name(),
                categoryService.getReference(request.categoryId()),
                request.price(),
                request.sku()
        );
    }

    // helper method to convert item to response
    private ItemResponse toItemResponse(Item item){
        return new ItemResponse(
                item.getId(),
                item.getName(),
                item.getCategory().getId(),
                item.getCategory().getName(),
                item.getPrice(),
                item.getSku()
        );
    }

    public Item getItemReference(Integer id){
        if(!repo.existsById(id)){
            throw new ItemNotFoundException("No item found with id : "+id);
        }
        return repo.getReferenceById(id);
    }
}
