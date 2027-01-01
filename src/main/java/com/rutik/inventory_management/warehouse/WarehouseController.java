package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.WarehouseRequest;
import com.rutik.inventory_management.warehouse.dto.WarehouseResponse;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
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

@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouses")
@Validated
class WarehouseController {

    private final WarehouseService service;

    @PostMapping
    ResponseEntity<WarehouseResponse> add(@Valid @RequestBody WarehouseRequest request){
        WarehouseResponse warehouseResponse = service.add(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(warehouseResponse.id())
                .toUri();
        return ResponseEntity.created(location).body(warehouseResponse);
    }

    @GetMapping("/{id}")
    ResponseEntity<WarehouseResponse> get(@Positive @PathVariable Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    ResponseEntity<Page<WarehouseResponse>> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC)Pageable pageable
    ){
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @PatchMapping("/name/{id}")
    ResponseEntity<WarehouseResponse> updateName(@Positive @PathVariable Long id, @NotBlank @RequestParam String name){
        return ResponseEntity.ok(service.updateName(id, name));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@Positive @PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}