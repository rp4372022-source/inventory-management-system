package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntityAuditService {

    private EntityAuditRepo repo;

    public EntityAuditService(EntityAuditRepo repo) {
        this.repo = repo;
    }

    public void createSnapShot(String handler, Long id, EntityType entityType, EntityActionType entityActionType){
        EntityAudit log = new EntityAudit(
                entityType,
                id,
                entityActionType,
                handler
        );

        repo.save(log);
    }

    public EntityAudit getEntityAuditLogById(Long id){
        return repo.findById(id).orElseThrow( () -> new AuditNotFoundException("No audit found with id : "+id));
    }

    public List<EntityAudit> getAll(){
        return repo.findAll();
    }
}
