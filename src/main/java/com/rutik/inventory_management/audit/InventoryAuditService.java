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
    public void createSnapshot(InventoryAuditRequest request){
        InventoryAudit audit = new InventoryAudit(
                request.handler(),
                request.inventory().getId(),
                request.inventory().getItem().getId(),
                request.inventory().getItem().getName(),
                request.inventory().getShelf().getId(),
                request.inventory().getShelf().getName(),
                request.inventory().getShelf().getWarehouse().getId(),
                request.inventory().getShelf().getWarehouse().getName(),
                request.auditActionType(),
                request.oldQuantity(),
                request.newQuantity()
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
