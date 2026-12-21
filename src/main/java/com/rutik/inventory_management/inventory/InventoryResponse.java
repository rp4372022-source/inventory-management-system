package com.rutik.inventory_management.inventory;

public record InventoryResponse(
        Long inventoryId,
        Long shelfId,
        String shelfName,
        Long itemId,
        String sku,
        String itemName,
        Long itemQuantity,
        Long categoryId,
        String categoryName
) { }
