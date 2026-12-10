package com.rutik.inventory_management.warehouse;

import com.rutik.inventory_management.warehouse.dto.ShelfRequest;
import com.rutik.inventory_management.warehouse.dto.ShelfResponse;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shelf")
public class ShelfController {
    private ShelfService shelfService;

    public ShelfController(ShelfService shelfService){
        this.shelfService = shelfService;
    }

    @PostMapping("/add")
    public void add(@RequestBody ShelfRequest request){
        shelfService.add(request);
    }

    @GetMapping("/get/{id}")
    public ShelfResponse get(@PathVariable Long id){
        return shelfService.getById(id);
    }

    @PutMapping("/set/{id}")
    public void set(@PathVariable Long id, @RequestBody ShelfRequest request){
        shelfService.update(id, request);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        shelfService.delete(id);
    }

    @GetMapping("/getall")
    public List<ShelfResponse> getAll(){
        return shelfService.getAll();
    }
}
