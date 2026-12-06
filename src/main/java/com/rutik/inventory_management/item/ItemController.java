package com.rutik.inventory_management.item;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ItemResponse> addItem(@Valid @RequestBody ItemRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.add(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ItemResponse> getItem(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.getById(id));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<ItemResponse>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ItemResponse> updateItem(@PathVariable Integer id,@Valid @RequestBody ItemRequest item){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.update(id, item));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ItemResponse> deleteItem(@PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.deleteById(id));
    }
}
