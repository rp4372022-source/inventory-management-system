package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;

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
@RequestMapping("/shelves")
@RequiredArgsConstructor
class ShelfController {

    private final ShelfService shelfService;

    @PostMapping
    ResponseEntity<ShelfResponse> create(@Valid @RequestBody ShelfRequest request){
        ShelfResponse shelfResponse = shelfService.add(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(shelfResponse.id())
                .toUri();

        return ResponseEntity.created(location).body(shelfResponse);
    }

    @GetMapping("/{id}")
    ResponseEntity<ShelfResponse> update(@PathVariable Long id){
        return ResponseEntity.ok(shelfService.getById(id));
    }

    @PutMapping("/{id}")
    ResponseEntity<ShelfResponse> set(@PathVariable Long id, @Valid @RequestBody ShelfRequest request){
        return ResponseEntity.ok(shelfService.update(id, request));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id){
        shelfService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    ResponseEntity<Page<ShelfResponse>> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC)Pageable pageable
            ){
        return ResponseEntity.ok(shelfService.getAll(pageable));
    }
}
