package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.AddWarehouseRequest;
import com.rutik.inventory_management.warehouse.dto.WarehouseResponse;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/warehouse")
class WarehouseController {

    private WarehouseService service;

    WarehouseController(WarehouseService service){
        this.service = service;
    }
    //all mappings
    @PostMapping("/add")
    ResponseEntity<WarehouseResponse> add(@Valid @RequestBody AddWarehouseRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(request));
    }

    @GetMapping("/get/{id}")
    ResponseEntity<WarehouseResponse> get(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.get(id));
    }

    @GetMapping("/getall")
    ResponseEntity<List<WarehouseResponse>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }

    @PutMapping("/update/{id}")
    ResponseEntity<WarehouseResponse> update(@PathVariable Long id, @Valid @RequestBody AddWarehouseRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(service.update(id, request));
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<WarehouseResponse> delete(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.delete(id));
    }
}
