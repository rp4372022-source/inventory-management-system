package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) //Skips Hibernate Dirty Checking
public class EntityAuditService {

    private final EntityAuditRepo repo;

    @Transactional
    public void createSnapshot(
            String handler,
            Long entityId,
            EntityType entityType,
            EntityActionType entityActionType
    ){
        EntityAudit log = new EntityAudit(
                entityType,
                entityId,
                entityActionType,
                handler
        );

        repo.save(log);
    }

    public EntityAudit getEntityAuditLogById(Long entityId){
        return repo.findById(entityId)
                .orElseThrow( () -> new AuditNotFoundException("No audit found with id : "+ entityId));
    }

    public Page<EntityAudit> getAll(Pageable pageable){
        return repo.findAll(pageable);
    }
}
