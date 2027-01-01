package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.category.Category;
import com.rutik.inventory_management.category.CategoryService;
import com.rutik.inventory_management.warehouse.dto.WarehouseRequest;
import com.rutik.inventory_management.warehouse.dto.WarehouseResponse;
import com.rutik.inventory_management.warehouse.exception.WarehouseAlreadyExistException;
import com.rutik.inventory_management.warehouse.exception.WarehouseNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class WarehouseService {

    private final WarehouseRepo repo;
    private final EntityAuditService entityAuditService;
    private final CategoryService categoryService;

    @Transactional
    public WarehouseResponse add(WarehouseRequest request) {
        ensureWarehouseNotExists(request);

        Category category = categoryService.getEntityById(request.categoryId());
        Warehouse warehouse = repo.save(toWarehouse(request, category));

        entityAuditService.createSnapshot(
                "ADMIN",
                warehouse.getId(),
                EntityType.WAREHOUSE,
                EntityActionType.CREATE
        );

        return toWarehouseResponse(warehouse);
    }

    public WarehouseResponse get(Long id){
        return toWarehouseResponse(getEntityById(id));
    }

    public Page<WarehouseResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toWarehouseResponse);
    }

    @Transactional
    public WarehouseResponse updateName(Long id, String name){
        Warehouse existingWarehouse = getEntityById(id);

        existingWarehouse.setName(name);

        entityAuditService.createSnapshot(
                "ADMIN",
                existingWarehouse.getId(),
                EntityType.WAREHOUSE,
                EntityActionType.UPDATE_NAME);

        return toWarehouseResponse(existingWarehouse);
    }

    @Transactional
    public void delete(Long id){
        Warehouse warehouse = getEntityById(id);
        repo.delete(warehouse);

        entityAuditService.createSnapshot(
                "ADMIN",
                warehouse.getId(),
                EntityType.WAREHOUSE,
                EntityActionType.DELETE
        );
    }

    public WarehouseResponse toWarehouseResponse(Warehouse w){
        return new WarehouseResponse(
                w.getId(),
                w.getName(),
                w.getCode(),
                w.getCategory() == null ? null : w.getCategory().getId(),
                w.getCategory() == null ? null : w.getCategory().getName()
        );
    }

    public Warehouse toWarehouse(WarehouseRequest request, Category category){
        return Warehouse.builder()
                .name(request.name())
                .code(request.code())
                .category(category)
                .build();
    }

    public Warehouse getEntityById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new WarehouseNotFoundException("No warehouse found with id : "+id));
    }

    private void ensureWarehouseNotExists(WarehouseRequest request){
        if( repo.existsByNameIgnoreCaseAndCodeIgnoreCase(request.name(), request.code())){
            throw new WarehouseAlreadyExistException("Warehouse already exist");
        }
    }
}
