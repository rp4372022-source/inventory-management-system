package com.rutik.inventory_management.inventory;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
@Validated // so @positive can validate
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    ResponseEntity<InventoryResponse> add(@Valid @RequestBody InventoryRequest request){
        InventoryResponse response = inventoryService.add(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.inventoryId())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    ResponseEntity<InventoryResponse> get(@PathVariable Long id){
        return ResponseEntity.ok(inventoryService.get(id));
    }

    @PutMapping("/addstock/{id}")
    ResponseEntity<InventoryResponse> addStock(
            @PathVariable Long id,
            @NotNull(message = "Quantity is required")
            @Positive(message = "Quantity must be greater than zero")
            Long newQuantity
    ){
        return ResponseEntity.ok(inventoryService.addStock(id, newQuantity));
    }

    @PutMapping("/removestock/{id}")
    ResponseEntity<InventoryResponse> removeStock(
            @PathVariable Long id,
            @NotNull(message = "Quantity is required")
            @Positive(message = "Quantity must be greater than zero")
            Long newQuantity
    ){
        return ResponseEntity.ok(inventoryService.removeStock(id, newQuantity));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id){
        inventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    Page<InventoryResponse> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        return inventoryService.getAll(pageable);
    }
}
