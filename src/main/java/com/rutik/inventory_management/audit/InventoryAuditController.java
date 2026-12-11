package com.rutik.inventory_management.audit;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/audit")
class InventoryAuditController {

    private InventoryAuditService service;

    public InventoryAuditController(InventoryAuditService service) {
        this.service = service;
    }

    @GetMapping("/get/{id}")
    ResponseEntity<InventoryAudit> get(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.getInventoryAuditById(id));
    }

    @GetMapping("/getall")
    ResponseEntity<List<InventoryAudit>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }
}
