package com.rutik.inventory_management.item;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemResponse> addItem(@Valid @RequestBody ItemRequest request){
        ItemResponse itemResponse = itemService.add(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(itemResponse.id())
                .toUri();

        return ResponseEntity.created(location).body(itemResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> getItem(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(itemService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ItemResponse>> getAll(){
        return ResponseEntity.ok(itemService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponse> updateItem(@PathVariable Long id,@Valid @RequestBody ItemRequest request){
        return ResponseEntity.ok(itemService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id){
        itemService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
