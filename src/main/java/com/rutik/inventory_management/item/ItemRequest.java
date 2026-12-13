package com.rutik.inventory_management.item;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemRequest( //request by user
    @NotBlank(message = "Item name cannot be null")
    String name,

    @NotNull(message = "category id cannot be null")
    @Positive(message = "category id must be greater then zero")
    Long categoryId,

    @NotNull(message = "price cannot be null")
    @PositiveOrZero(message = "price cannot be negative")
    BigDecimal price,

    @NotBlank(message = "sku cannot be blank")
    @Size(max = 40, message = "sku length cannot be greater then 40")
    String sku,

   @NotNull(message = "supplier id cannot be null")
   @Positive(message = "supplier id id must be greater then zero")
   Long supplierId

) { }
