package com.rutik.inventory_management.inventory;

import lombok.Builder;

public record InventoryResponse(
        Long inventoryId,
        Long warehouseId,
        String warehouseName,
        String warehouseCode,
        Long shelfId,
        String shelfName,
        Long itemId,
        String sku,
        String itemName,
        Long itemQuantity,
        Long subCategoryId,
        String subCategoryName,
        Long categoryId,
        String categoryName,
        Long supplierId,
        String supplierName

) {
    @Builder
    public InventoryResponse {}
}
