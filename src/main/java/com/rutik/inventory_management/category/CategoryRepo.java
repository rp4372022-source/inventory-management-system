package com.rutik.inventory_management.category;

import org.springframework.data.jpa.repository.JpaRepository;

interface CategoryRepo extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
}
