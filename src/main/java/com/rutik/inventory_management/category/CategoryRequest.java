package com.rutik.inventory_management.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest (
        @NotBlank(message = "category cannot be blank")
        @Size(max = 50, message = "Category name cannot exceed 50 characters")
        String name
){
        public CategoryRequest{
                name = (name == null) ? null : name.strip().replaceAll("\\s+","").toUpperCase();
        }
}
