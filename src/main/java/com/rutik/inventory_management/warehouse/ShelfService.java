package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;
import com.rutik.inventory_management.warehouse.exception.ShelfNotFoundException;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ShelfService {
    private ShelfRepo shelfRepo;
    private WarehouseService warehouseService;

    public ShelfService(ShelfRepo shelfRepo, WarehouseService warehouseService){
        this.shelfRepo = shelfRepo;
        this.warehouseService = warehouseService;
    }

    public ShelfResponse add(ShelfRequest request){
        Shelf savedShelf = shelfRepo.save(toShelf(request));
        return toShelfResponse(savedShelf);
    }

    public ShelfResponse getById(int id){
        Shelf shelf = shelfRepo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id "+id)
        );

        return toShelfResponse(shelf);
    }

    public List<ShelfResponse> getAll(){
        return shelfRepo.findAll().stream()
                .map(this::toShelfResponse).toList();
    }


    public void update(int id, ShelfRequest shelfRequest){
        if(shelfRepo.existsById(id)){
            shelfRepo.save(toShelf(shelfRequest));
        } else {
            throw new ShelfNotFoundException("No shelf found with id = "+id);
        }
    }

    public void delete(int id){
        Shelf shelf = shelfRepo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id = "+id)
        );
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
                shelf.getShelfName(),
                shelf.getMaxCapacity()
        );
    }

    public boolean verifyShelf(Integer id) {
        return shelfRepo.existsById(id);
    }

    public Shelf getShelfReference(int id){
        if(!shelfRepo.existsById(id)){
            throw new ShelfNotFoundException("No shelf found with id : "+id);
        }
        return shelfRepo.getReferenceById(id);
    }

    public Shelf getShelfById(Integer id) {
        return shelfRepo.findById(id).orElseThrow(
                () -> new ShelfNotFoundException("No shelf found with id : "+id)
        );
    }
}
