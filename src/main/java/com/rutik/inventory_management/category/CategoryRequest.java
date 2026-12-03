package com.rutik.inventory_management.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CategoryRequest (
        @NotNull(message = "category cannot be null")
        @NotBlank(message = "category cannot be blank")
        String categoryName
){
}
