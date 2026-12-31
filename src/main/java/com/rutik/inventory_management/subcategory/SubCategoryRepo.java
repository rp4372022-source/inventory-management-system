package com.rutik.inventory_management.subcategory;

import org.springframework.data.jpa.repository.JpaRepository;

interface SubCategoryRepo extends JpaRepository<SubCategory, Long> {
    boolean existsByName(String name);
}
