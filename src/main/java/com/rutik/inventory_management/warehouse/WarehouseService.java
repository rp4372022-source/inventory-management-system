package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.AddWarehouseRequest;
import com.rutik.inventory_management.warehouse.dto.WarehouseResponse;
import com.rutik.inventory_management.warehouse.exception.WarehouseAlreadyExistException;
import com.rutik.inventory_management.warehouse.exception.WarehouseNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WarehouseService {
    private WarehouseRepo repo;

    public WarehouseService(WarehouseRepo repo){
        this.repo = repo;
    }

    //crud
    @Transactional
    public WarehouseResponse add(AddWarehouseRequest request) {
        if (repo.existsByName(request.name()))
            throw new WarehouseAlreadyExistException("Warehouse already exists with name : " + request.name());
        if (repo.existsByCode(request.code()))
            throw new WarehouseAlreadyExistException("Warehouse already exists with code : " + request.code());

        return toWarehouseResponse(repo.save(toWarehouse(request)));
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

        return toWarehouseResponse(repo.save(existingWarehouse));
    }

    @Transactional
    public WarehouseResponse delete(Long id){
        Warehouse warehouse = repo.findById(id).orElseThrow(
                () -> new WarehouseNotFoundException("No warehouse found with id : "+id)
        );

        repo.deleteById(id);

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
}
