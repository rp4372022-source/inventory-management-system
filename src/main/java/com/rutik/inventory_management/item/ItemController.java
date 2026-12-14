package com.rutik.inventory_management.item;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService){
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<ItemResponse> addItem(@Valid @RequestBody ItemRequest request){
//        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.add(request));
        ItemResponse itemResponse = itemService.add(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(itemResponse.id())
                .toUri();

        return ResponseEntity.created(location).body(itemResponse);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ItemResponse> getItem(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.getById(id));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<ItemResponse>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ItemResponse> updateItem(@PathVariable Long id,@Valid @RequestBody ItemRequest item){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.update(id, item));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id){
        itemService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
