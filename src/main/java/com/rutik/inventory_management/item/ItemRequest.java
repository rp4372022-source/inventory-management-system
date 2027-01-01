package com.rutik.inventory_management.item;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemRequest(
    @NotBlank(message = "Item name cannot be blank")
    @Size(max = 40, message = "name length must between 1 to 40")
    String name,

    @NotNull(message = "sub category id required")
    @Positive(message = "sub category id must be positive")
    Long subCategoryId,

    @NotNull(message = "price required")
    @PositiveOrZero(message = "price cannot be negative")
    @Digits(integer = 10, fraction = 2, message = "price must have at most two decimal places")
    BigDecimal price,

    @NotBlank(message = "sku cannot be blank")
    @Size(max = 40, message = "sku length must between 1 to 40")
    String sku,

   @NotNull(message = "supplier id required")
   @Positive(message = "supplier id must be positive")
   Long supplierId

) {
    public ItemRequest{
        name = (name == null) ? null : name.strip();
        sku = (sku == null) ? null : sku.strip().replaceAll("\\s+","").toUpperCase();
    }
}
