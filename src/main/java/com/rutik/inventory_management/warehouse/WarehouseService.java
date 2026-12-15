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

    //crud
    @Transactional
    public WarehouseResponse add(AddWarehouseRequest request) {
        if (repo.existsByName(request.name()))
            throw new WarehouseAlreadyExistException("Warehouse already exists with name : " + request.name());
        if (repo.existsByCode(request.code()))
            throw new WarehouseAlreadyExistException("Warehouse already exists with code : " + request.code());

        Warehouse warehouse = repo.save(toWarehouse(request));
        entityAuditService.createSnapShot("ADMIN",warehouse.getId(), EntityType.WAREHOUSE, EntityActionType.CREATE);
        return toWarehouseResponse(warehouse);
    }

    public WarehouseResponse get(Long id){
        return toWarehouseResponse(repo.findById(id).
                orElseThrow(
                () -> new WarehouseNotFoundException("No warehouse found with id : "+id)
        ));
    }

    public List<WarehouseResponse> getAll(){
        return repo.findAll().stream()
                .map(this::toWarehouseResponse)
                .toList();
    }

    @Transactional
    public WarehouseResponse update(Long id, AddWarehouseRequest request){
        Warehouse existingWarehouse = repo.findById(id).orElseThrow(
                () -> new WarehouseNotFoundException("No warehouse found with id : "+id)
        );

        existingWarehouse.setName(request.name());
        existingWarehouse.setCode(request.code());

        entityAuditService.createSnapShot("ADMIN",existingWarehouse.getId(), EntityType.WAREHOUSE, EntityActionType.UPDATE);
        return toWarehouseResponse(repo.save(existingWarehouse));
    }

    @Transactional
    public WarehouseResponse delete(Long id){
        Warehouse warehouse = repo.findById(id).orElseThrow(
                () -> new WarehouseNotFoundException("No warehouse found with id : "+id)
        );

        repo.deleteById(id);

        entityAuditService.createSnapShot("ADMIN",warehouse.getId(), EntityType.WAREHOUSE, EntityActionType.DELETE);
        return toWarehouseResponse(warehouse);
    }

    //helper methods
    public WarehouseResponse toWarehouseResponse(Warehouse warehouse){
        return new WarehouseResponse(
                warehouse.getId(),
                warehouse.getName(),
                warehouse.getCode()
        );
    }
    public Warehouse toWarehouse(AddWarehouseRequest request){
        return new Warehouse(
                request.name(),
                request.code()
        );
    }

    public Warehouse getReference(Long id) {
//        return repo.getReferenceById(id); >> it returns lazy loaded proxy, better throw the exception with eger loading
        return repo.findById(id).orElseThrow(
                () -> new WarehouseNotFoundException("No warehouse found with id : "+id)
        );
    }

    public Warehouse getEntityById(Long id) {
        return repo.findById(id)
                .orElseThrow( () ->  new WarehouseNotFoundException("No warehouse found with id : "+id));
    }
}
