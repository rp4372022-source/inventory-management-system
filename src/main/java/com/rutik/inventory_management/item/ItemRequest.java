package com.rutik.inventory_management.item;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemRequest( //request by user
    @NotBlank(message = "Item name cannot be blank")
    @Size(max = 40, message = "name length must between 1 to 40")
    String name,

    @NotNull(message = "category id required")
    @Positive(message = "category id must be positive")
    Long categoryId,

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
