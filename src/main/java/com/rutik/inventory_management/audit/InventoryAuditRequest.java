package com.rutik.inventory_management.audit;
import com.rutik.inventory_management.inventory.Inventory;
import com.rutik.inventory_management.item.Item;
import com.rutik.inventory_management.warehouse.Shelf;

public record InventoryAuditRequest(
        String handler,
        Inventory inventory,
        Shelf shelf,
        Item item,
        AuditActionType auditActionType,
        Long oldQuantity,
        Long newQuantity
) { }
