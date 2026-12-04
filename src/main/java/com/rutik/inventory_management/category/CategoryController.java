package com.rutik.inventory_management.category;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private CategoryService service;

    public CategoryController(CategoryService service){
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<CategoryResponse> add(@Valid @RequestBody CategoryRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(service.add(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<CategoryResponse> get(@Valid @PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).body(service.get(id));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<CategoryResponse>> get(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }

    @PutMapping("/set/{id}")
    public ResponseEntity<CategoryResponse> update(@Valid @PathVariable Integer id,@Valid @RequestBody CategoryRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(service.update(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<CategoryResponse> delete(@Valid @PathVariable Integer id){
        return ResponseEntity.status(HttpStatus.OK).body(service.delete(id));
    }
}
