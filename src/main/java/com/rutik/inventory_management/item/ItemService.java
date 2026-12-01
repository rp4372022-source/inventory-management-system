package com.rutik.inventory_management.item;

import com.rutik.inventory_management.exception.ItemException;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepo repo;

    public ItemService(ItemRepo itemRepo){
        repo = itemRepo;
    }

    public ItemResponseDTO add(ItemRequestDTO itemRequestDTO){
        return toItemResponseDTO(repo.save(toItem(itemRequestDTO)));
    }

    public ItemResponseDTO getById(Integer id){
        Item item = repo.findById(id).orElseThrow(
                () -> new ItemException("No item found with id : " + id)
        );

        return toItemResponseDTO(item);
    }

    public ItemResponseDTO getItemBySku(String sku){
        return toItemResponseDTO(repo.getItemBySku(sku));
    }

    public List<ItemResponseDTO> getAll(){
        return repo.findAll()
                .stream()
                .map(item -> toItemResponseDTO(item))
                .toList();
    }

    public void update(long id, ItemRequestDTO itemReq){
        //fetch existing item
        Item existingItem = repo.getItemByItemId(id);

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
    private Item toItem(ItemRequestDTO itemRequestDTO){
        return new Item(
                itemRequestDTO.name(),
                itemRequestDTO.category(),
                itemRequestDTO.price(),
                itemRequestDTO.sku()
        );
    }

    // helper method to convert item to response
    private ItemResponseDTO toItemResponseDTO(Item item){
        return new ItemResponseDTO(
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getPrice(),
                item.getSku()
        );
    }

    public boolean verifyItem(Integer id) {
        return repo.existsById(id);
    }
}
