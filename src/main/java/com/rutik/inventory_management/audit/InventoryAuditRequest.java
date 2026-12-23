package com.rutik.inventory_management.audit;
import com.rutik.inventory_management.inventory.Inventory;

public record InventoryAuditRequest(
        String handler,
        Inventory inventory,
        AuditActionType auditActionType,
        Long oldQuantity,
        Long newQuantity
) { }
