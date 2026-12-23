package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.AddWarehouseRequest;
import com.rutik.inventory_management.warehouse.dto.WarehouseResponse;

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

@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouses")
class WarehouseController {

    private final WarehouseService service;

    @PostMapping
    ResponseEntity<WarehouseResponse> add(@Valid @RequestBody AddWarehouseRequest request){
        WarehouseResponse warehouseResponse = service.add(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(warehouseResponse.id())
                .toUri();
        return ResponseEntity.created(location).body(warehouseResponse);
    }

    @GetMapping("/{id}")
    ResponseEntity<WarehouseResponse> get(@PathVariable Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    ResponseEntity<Page<WarehouseResponse>> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC)Pageable pageable
    ){
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @PutMapping("/{id}")
    ResponseEntity<WarehouseResponse> update(@PathVariable Long id, @Valid @RequestBody AddWarehouseRequest request){
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}