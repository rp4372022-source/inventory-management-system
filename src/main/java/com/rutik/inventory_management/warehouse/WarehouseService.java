package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.warehouse.dto.AddWarehouseRequest;
import com.rutik.inventory_management.warehouse.dto.WarehouseResponse;
import com.rutik.inventory_management.warehouse.exception.WarehouseAlreadyExistException;
import com.rutik.inventory_management.warehouse.exception.WarehouseNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class WarehouseService {

    private final WarehouseRepo repo;
    private final EntityAuditService entityAuditService;

    @Transactional
    public WarehouseResponse add(AddWarehouseRequest request) {
        Warehouse warehouse = repo.findByNameOrCode(request.name(), request.code());
        if( warehouse != null){
            throw new WarehouseAlreadyExistException("Warehouse already exist with details : {"+
                    warehouse.getId()+
                    warehouse.getName()+
                    warehouse.getCode()+ "}"
            );
        }
        warehouse = repo.save(toWarehouse(request));
        entityAuditService.createSnapShot(
                "ADMIN",
                warehouse.getId(),
                EntityType.WAREHOUSE,
                EntityActionType.CREATE
        );

        return toWarehouseResponse(warehouse);
    }

    @Transactional(readOnly = true)
    public WarehouseResponse get(Long id){
        return toWarehouseResponse(getEntityById(id));
    }

    @Transactional(readOnly = true)
    public List<WarehouseResponse> getAll(){
        return repo.findAll().stream()
                .map(this::toWarehouseResponse)
                .toList();
    }

    @Transactional
    public WarehouseResponse update(Long id, AddWarehouseRequest request){
        Warehouse existingWarehouse = getEntityById(id);

        existingWarehouse.setName(request.name());
        existingWarehouse.setCode(request.code());

        entityAuditService.createSnapShot(
                "ADMIN"
                ,existingWarehouse.getId(),
                EntityType.WAREHOUSE,
                EntityActionType.UPDATE);

        return toWarehouseResponse(existingWarehouse);
    }

    @Transactional
    public void delete(Long id){
        Warehouse warehouse = repo.findById(id)
                .orElseThrow(() -> new WarehouseNotFoundException("No warehouse found with id : "+id));

        repo.deleteById(id);

        entityAuditService.createSnapShot(
                "ADMIN",
                warehouse.getId(),
                EntityType.WAREHOUSE,
                EntityActionType.DELETE
        );
    }

    //helper methods
    public WarehouseResponse toWarehouseResponse(Warehouse w){
        return new WarehouseResponse(w.getId(), w.getName(), w.getCode());
    }
    public Warehouse toWarehouse(AddWarehouseRequest request){
        return new Warehouse(request.name(), request.code());
    }

    public Warehouse getReference(Long id) {
        return repo.findById(id)
                .orElseThrow( () -> new WarehouseNotFoundException("No warehouse found with id : "+id));
    }

    public Warehouse getEntityById(Long id) {
        return repo.findById(id)
                .orElseThrow( () ->  new WarehouseNotFoundException("No warehouse found with id : "+id));
    }
}
