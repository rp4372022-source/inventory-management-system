package com.rutik.inventory_management.subcategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SubCategoryRequest (
        @NotBlank(message = "category cannot be blank")
        @Size(max = 50, message = "Category name cannot exceed 50 characters")
        String name,

        @Positive(message = "Category must be positive")
        Long categoryId
){
        public SubCategoryRequest{
                name = (name == null) ? null : name.strip().replaceAll("\\s+","").toUpperCase();
        }
}
