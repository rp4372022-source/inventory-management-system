package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.audit.EntityActionType;
import com.rutik.inventory_management.audit.EntityAuditService;
import com.rutik.inventory_management.audit.EntityType;
import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;
import com.rutik.inventory_management.warehouse.exception.ShelfNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class ShelfService {

    private final ShelfRepo shelfRepo;
    private final WarehouseService warehouseService;
    private final EntityAuditService entityAuditService;

    public ShelfResponse add(ShelfRequest request){
        Shelf savedShelf = shelfRepo.save(toShelf(request));

        entityAuditService.createSnapShot("ADMIN",savedShelf.getId(), EntityType.SHELF, EntityActionType.CREATE);
        return toShelfResponse(savedShelf);
    }

    public ShelfResponse getById(Long id){
        Shelf shelf = shelfRepo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id "+id)
        );

        return toShelfResponse(shelf);
    }

    public List<ShelfResponse> getAll(){
        return shelfRepo.findAll().stream()
                .map(this::toShelfResponse).toList();
    }


    public void update(Long id, ShelfRequest shelfRequest){
        Shelf shelf = shelfRepo.findById(id).orElseThrow( () -> new ShelfNotFoundException("No shelf found with id = "+id));

        entityAuditService.createSnapShot("ADMIN",shelf.getId(), EntityType.SHELF, EntityActionType.UPDATE);

        shelf.setName(shelfRequest.name());
        shelf.setMaxCapacity(shelfRequest.capacity());
        shelf.setWarehouse(warehouseService.getReference(shelfRequest.warehouseId()));
        shelfRepo.save(shelf);
    }

    public void delete(Long id){
        Shelf shelf = shelfRepo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id = "+id)
        );
        entityAuditService.createSnapShot("ADMIN",shelf.getId(), EntityType.SHELF, EntityActionType.DELETE);
        shelfRepo.delete(shelf);
    }

    //helper method to convert shelfReq to shelf
    private Shelf toShelf(ShelfRequest req){
        Warehouse warehouse =  warehouseService.getReference(req.warehouseId());
        return new Shelf(warehouse, req.name(),req.capacity());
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

    public boolean verifyShelf(Long id) {
        return shelfRepo.existsById(id);
    }

    public Shelf getShelfReference(Long id){
        if(!shelfRepo.existsById(id)){
            throw new ShelfNotFoundException("No shelf found with id : "+id);
        }
        return shelfRepo.getReferenceById(id);
    }

    public Shelf getShelfById(Long id) {
        return shelfRepo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id : "+id)
        );
    }
}
