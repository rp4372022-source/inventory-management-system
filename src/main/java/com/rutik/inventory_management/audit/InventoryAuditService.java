package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventoryAuditService {
    private final InventoryAuditRepo repo;

    @Transactional
    public void createSnapshot(InventoryAuditRequest inventoryAuditRequest){
        InventoryAudit audit = new InventoryAudit(
                inventoryAuditRequest.handler(),
                inventoryAuditRequest.inventory().getId(),
                inventoryAuditRequest.item().getId(),
                inventoryAuditRequest.item().getName(),
                inventoryAuditRequest.shelf().getId(),
                inventoryAuditRequest.shelf().getName(),
                inventoryAuditRequest.shelf().getWarehouse().getId(),
                inventoryAuditRequest.shelf().getWarehouse().getName(),
                inventoryAuditRequest.auditActionType(),
                inventoryAuditRequest.oldQuantity(),
                inventoryAuditRequest.newQuantity()
        );

        repo.save(audit);
    }

    public InventoryAudit getInventoryAuditById(Long id){
        return repo.findById(id).orElseThrow( () -> new AuditNotFoundException("No audit found with id : "+id));
    }

    public Page<InventoryAudit> getAll(Pageable pageable){
        return repo.findAll(pageable);
    }
}
