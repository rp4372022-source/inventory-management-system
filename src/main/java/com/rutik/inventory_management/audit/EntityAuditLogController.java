package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/audit")
public class EntityAuditLogController {

    private EntityAuditLogService service;

    @GetMapping("/get/{id}")
    ResponseEntity<EntityAuditLog> get(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.getEntityAuditLogById(id));
    }

    @GetMapping("/getall")
    ResponseEntity<List<EntityAuditLog>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }
}