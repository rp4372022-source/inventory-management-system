package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;
import com.rutik.inventory_management.warehouse.exception.ShelfAlreadyExistsException;
import com.rutik.inventory_management.warehouse.exception.ShelfNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@RequiredArgsConstructor
@Service
public class ShelfService {

    private final ShelfRepo repo;
    private final WarehouseService warehouseService;
    private final EntityAuditService entityAuditService;

    @Transactional
    public ShelfResponse add(ShelfRequest request){
        if(repo.existsByNameIgnoreCase(request.name().strip())){
            throw new ShelfAlreadyExistsException("Shelf already exists with name : "+request.name());
        }

        Warehouse warehouse = warehouseService.getEntityById(request.warehouseId());
        Shelf savedShelf = repo.save(toShelf(request, warehouse));

        entityAuditService.createSnapShot(
                "ADMIN",
                savedShelf.getId(),
                EntityType.SHELF,
                EntityActionType.CREATE
        );

        return toShelfResponse(savedShelf);
    }

    @Transactional(readOnly = true)
    public ShelfResponse getById(Long id){
        return toShelfResponse(getEntityById(id));
    }

    @Transactional(readOnly = true)
    public List<ShelfResponse> getAll(){
        return repo.findAll()
                .stream()
                .map(this::toShelfResponse)
                .toList();
    }


    @Transactional
    public ShelfResponse update(Long id, ShelfRequest shelfRequest){
        Shelf shelf = getEntityById(id);

        shelf.setName(shelfRequest.name());
        shelf.setMaxCapacity(shelfRequest.capacity());
        shelf.setWarehouse(warehouseService.getReference(shelfRequest.warehouseId()));

        entityAuditService.createSnapShot(
                "ADMIN",
                shelf.getId(),
                EntityType.SHELF,
                EntityActionType.UPDATE
        );

        return toShelfResponse(shelf);
    }

    public void delete(Long id){
        Shelf shelf = getEntityById(id);

        entityAuditService.createSnapShot(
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

    // alternative getEntityById there , deleting soon (for now 3 usages)
    public Shelf getShelfReference(Long id){
        if(!repo.existsById(id)){
            throw new ShelfNotFoundException("No shelf found with id : "+id);
        }
        return repo.getReferenceById(id);
    }

    public Shelf getEntityById(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id : "+id)
        );
    }
}
