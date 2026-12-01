package com.rutik.inventory_management.item;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/item")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService){
        this.itemService = itemService;
    }

    @PostMapping("/add")
    public void addItem(@RequestBody ItemRequestDTO item){
        itemService.add(item);
    }

    @GetMapping("/get/{id}")
    public ItemResponseDTO getItem(@PathVariable Integer id){
        return itemService.getById(id);
    }

    @GetMapping("/getall")
    public List<ItemResponseDTO> getAll(){
        return itemService.getAll();
    }

    @PutMapping("/update/{id}")
    public void updateItem(@PathVariable long id,@RequestBody ItemRequestDTO item){
        itemService.update(id, item);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteItem(@PathVariable int id){
        itemService.deleteById(id);
    }
}
