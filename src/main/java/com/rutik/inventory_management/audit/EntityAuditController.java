package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/entityaudit")
public class EntityAuditController {

    private EntityAuditService service;

    public EntityAuditController(EntityAuditService service) {
        this.service = service;
    }

    @GetMapping("/get/{id}")
    ResponseEntity<EntityAudit> get(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.getEntityAuditLogById(id));
    }

    @GetMapping("/getall")
    ResponseEntity<List<EntityAudit>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }
}