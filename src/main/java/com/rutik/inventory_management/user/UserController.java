package com.rutik.inventory_management.user;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final UserService service;

    @PostMapping
    @PreAuthorize("hasRole({'OWNER','ADMIN','SYSTEM_ADMIN','WAREHOUSE_MANAGER'})")
    ResponseEntity<UserResponse> add(@Valid @RequestBody UserRequest request){
        UserResponse response = service.add(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.userId())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole({'OWNER','ADMIN','SYSTEM_ADMIN','WAREHOUSE_MANAGER'})")
    ResponseEntity<UserResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    @PreAuthorize("hasRole({'OWNER','ADMIN','SYSTEM_ADMIN'})")
    ResponseEntity<Page<UserResponse>> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC)Pageable pageable
    ){
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @PatchMapping("/changerole/{id}")
    @PreAuthorize("hasRole({'OWNER','ADMIN','SYSTEM_ADMIN'})")
    ResponseEntity<UserResponse> changeRole(@PathVariable Long id, @RequestParam Role role){
        return ResponseEntity.ok(service.changeRole(id, role));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole({'OWNER','ADMIN','SYSTEM_ADMIN'})")
    ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
