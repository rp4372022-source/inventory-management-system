package com.rutik.inventory_management.supplier;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supplier")
public class SupplierController {
    private SupplierService service;

    public SupplierController(SupplierService service){
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<SupplierResponse> add(@Valid @RequestBody SupplierRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<SupplierResponse> getItem(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.getById(id));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<SupplierResponse>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SupplierResponse> updateItem(@PathVariable Long id,@Valid @RequestBody SupplierRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(service.update(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<SupplierResponse> deleteItem(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.delete(id));
    }
}
