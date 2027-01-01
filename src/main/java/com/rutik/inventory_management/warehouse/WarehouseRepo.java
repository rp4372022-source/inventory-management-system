package com.rutik.inventory_management.warehouse;

import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

interface WarehouseRepo extends JpaRepository<Warehouse,Long> {

    boolean existsByNameIgnoreCaseAndCodeIgnoreCase(String name, String code);

    @EntityGraph(attributePaths = {"category"})
    @Override
    Page<Warehouse> findAll(@NonNull Pageable pageable);
}
