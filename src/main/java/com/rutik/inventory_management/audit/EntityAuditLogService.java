package com.rutik.inventory_management.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EntityAuditLogService {

    private EntityAuditLogRepo repo;

    public void createSnapShot(String handler,Long id,EntityType entityType, EntityActionType entityActionType){
        EntityAuditLog log = new EntityAuditLog(
                entityType,
                id,
                entityActionType,
                handler
        );

        repo.save(log);
    }

    public EntityAuditLog getEntityAuditLogById(Long id){
        return repo.findById(id).orElseThrow( () -> new AuditNotFoundException("No audit found with id : "+id));
    }

    public List<EntityAuditLog> getAll(){
        return repo.findAll();
    }
}
