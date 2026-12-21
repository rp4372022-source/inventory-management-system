package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/entity-audits")
@RequiredArgsConstructor
public class EntityAuditController {

    private final EntityAuditService service;

    @GetMapping("/{id}")
    ResponseEntity<EntityAudit> get(@PathVariable Long id){
        return ResponseEntity.ok(service.getEntityAuditLogById(id));
    }

    @GetMapping
    ResponseEntity<Page<EntityAudit>> getAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        return ResponseEntity.ok(service.getAll(pageable));
    }
}