package com.rutik.inventory_management.audit;

import com.rutik.inventory_management.inventory.Inventory;
import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.warehouse.Shelf;
import com.rutik.inventory_management.warehouse.WarehouseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryAuditService {
    private final WarehouseService warehouseService;
    private InventoryAuditRepo repo;

    public InventoryAuditService(InventoryAuditRepo repo, WarehouseService warehouseService) {
        this.repo = repo;
        this.warehouseService = warehouseService;
    }

    public void createSnapShot(String handler, Inventory inventory, Shelf shelf, Item item, ActionAuditType actionAuditType, Long oldQuantity, Long newQuantity){
        InventoryAudit audit = new InventoryAudit(
                handler,
                inventory.getId(),
                item.getId(),
                item.getName(),
                shelf.getId(),
                shelf.getName(),
                shelf.getWarehouse().getId(),
                shelf.getWarehouse().getName(),
                actionAuditType,
                oldQuantity,
                newQuantity
        );

        repo.save(audit);
    }

    public InventoryAudit getInventoryAuditById(Long id){
        return repo.findById(id).orElseThrow( () -> new AuditNotFoundException("No audit found with id : "+id));
    }

    public List<InventoryAudit> getAll(){
        return repo.findAll();
    }
}
