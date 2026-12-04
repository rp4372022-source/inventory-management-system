package com.rutik.inventory_management.shelf;

import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.item.exception.ItemNotFoundException;
import com.rutik.inventory_management.shelf.dto.ShelfRequest;
import com.rutik.inventory_management.shelf.dto.ShelfResponse;
import com.rutik.inventory_management.shelf.exception.ShelfNotFoundException;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ShelfService {
    private ShelfRepo shelfRepo;

    public ShelfService(ShelfRepo shelfRepo){
        this.shelfRepo = shelfRepo;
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
        return new Shelf(req.name(),req.capacity());
    }
    //helper method to convert shelf to response
    private ShelfResponse toShelfResponse(Shelf shelf){
        return new ShelfResponse(
                shelf.getId(),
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
