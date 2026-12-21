package com.rutik.inventory_management.inventory;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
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

    @PutMapping("/{id}")
    ResponseEntity<InventoryResponse> set(@PathVariable Long id, @Valid @RequestBody InventoryRequest inventory){
        return ResponseEntity.ok(inventoryService.update(id, inventory));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        inventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getall")
    public Page<InventoryResponse> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        return inventoryService.getAll(pageable);
    }
}
