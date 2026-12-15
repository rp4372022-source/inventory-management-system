package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/shelves")
@RequiredArgsConstructor
public class ShelfController {

    private final ShelfService shelfService;

    @PostMapping
    public ResponseEntity<ShelfResponse> add(@RequestBody ShelfRequest request){
        ShelfResponse shelfResponse = shelfService.add(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(shelfResponse.id())
                .toUri();

        return ResponseEntity.created(location).body(shelfResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShelfResponse> get(@PathVariable Long id){
        return ResponseEntity.ok(shelfService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShelfResponse> set(@PathVariable Long id, @RequestBody ShelfRequest request){
        return ResponseEntity.ok(shelfService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ShelfResponse>> getAll(){
        return ResponseEntity.ok(shelfService.getAll());
    }
}
