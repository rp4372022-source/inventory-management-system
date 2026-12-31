package com.rutik.inventory_management.subcategory;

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
@RequestMapping("/subcategories")
@RequiredArgsConstructor
public class SubCategoryController {

    private final SubCategoryService service;

    @PostMapping
    public ResponseEntity<SubCategoryResponse> add(@Valid @RequestBody SubCategoryRequest request){
        SubCategoryResponse categoryResponse = service.add(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(categoryResponse.categoryId())
                .toUri();

        return ResponseEntity.created(location).body(categoryResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> get(@PathVariable Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    public ResponseEntity<Page<SubCategoryResponse>> get(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC)Pageable pageable
            ){
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SubCategoryResponse> update(@PathVariable Long id, @RequestParam String name){
        return ResponseEntity.ok(service.updateName(id, name));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
