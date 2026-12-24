package com.rutik.inventory_management.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;

interface ShelfRepo extends JpaRepository<Shelf, Long> {
    boolean existsByNameIgnoreCase(String trim);

    boolean existsByWarehouse_IdAndNameIgnoreCase(Long id, String name);
}
