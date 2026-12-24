package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;
import com.rutik.inventory_management.warehouse.exception.ShelfAlreadyExistsException;
import com.rutik.inventory_management.warehouse.exception.ShelfNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ShelfService {

    private final ShelfRepo repo;
    private final WarehouseService warehouseService;
    private final EntityAuditService entityAuditService;

    @Transactional
    public ShelfResponse add(ShelfRequest request){
        if(repo.existsByWarehouse_IdAndNameIgnoreCase(request.warehouseId(), request.name().strip())){
            throw new ShelfAlreadyExistsException("Shelf already exists in warehouse with name : "+request.name());
        }

        Warehouse warehouse = warehouseService.getEntityById(request.warehouseId());
        Shelf savedShelf = repo.save(toShelf(request, warehouse));

        entityAuditService.createSnapshot(
                "ADMIN",
                savedShelf.getId(),
                EntityType.SHELF,
                EntityActionType.CREATE
        );

        return toShelfResponse(savedShelf);
    }

    public ShelfResponse getById(Long id){
        return toShelfResponse(getEntityById(id));
    }

    public Page<ShelfResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(this::toShelfResponse);
    }

    @Transactional
    public ShelfResponse update(Long id, ShelfRequest shelfRequest){
        Shelf shelf = getEntityById(id);

        shelf.setName(shelfRequest.name());
        shelf.setMaxCapacity(shelfRequest.capacity());
        shelf.setWarehouse(warehouseService.getEntityById(shelfRequest.warehouseId()));

        entityAuditService.createSnapshot(
                "ADMIN",
                shelf.getId(),
                EntityType.SHELF,
                EntityActionType.UPDATE
        );

        return toShelfResponse(shelf);
    }

    @Transactional
    public void delete(Long id){
        Shelf shelf = getEntityById(id);

        entityAuditService.createSnapshot(
                "ADMIN",
                shelf.getId(),
                EntityType.SHELF,
                EntityActionType.DELETE
        );

        repo.delete(shelf);
    }

    //helper method to convert shelfReq to shelf
    private Shelf toShelf(ShelfRequest req, Warehouse warehouse){
        return new Shelf(warehouse, req.name(), req.capacity());
    }
    //helper method to convert shelf to response
    private ShelfResponse toShelfResponse(Shelf shelf){
        return new ShelfResponse(
                shelf.getId(),
                shelf.getWarehouse().getId(),
                shelf.getName(),
                shelf.getMaxCapacity()
        );
    }

    public Shelf getEntityById(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id : "+id)
        );
    }
}
