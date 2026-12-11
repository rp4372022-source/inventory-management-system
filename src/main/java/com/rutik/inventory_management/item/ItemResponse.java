package com.rutik.inventory_management.item;

import java.math.BigDecimal;

public record ItemResponse (
    Long id,
    String name,
    Long categoryId,
    String categoryName,
    BigDecimal price,
    String sku,
    Long supplierId,
    String supplierName
){ }
