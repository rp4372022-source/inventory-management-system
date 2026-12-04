package com.rutik.inventory_management.item;

import java.math.BigDecimal;

public record ItemResponse (
    Integer id,
    String name,
    Integer categoryId,
    String categoryName,
    BigDecimal price,
    String sku
){ }
