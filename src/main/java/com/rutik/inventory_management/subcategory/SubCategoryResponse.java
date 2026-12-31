package com.rutik.inventory_management.subcategory;

public record SubCategoryResponse (
        Long subCategoryId,
        String subCategoryName,
        Long categoryId,
        String categoryName
){
}
