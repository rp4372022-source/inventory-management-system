package com.rutik.inventory_management.inventory;

public record InventoryResponse(
        int inventoryId,
        int shelfId,
        String shelfName,
        int itemId,
        String sku,
        String itemName,
        int itemQuantity,
        int categoryId,
        String categoryName
) { }
