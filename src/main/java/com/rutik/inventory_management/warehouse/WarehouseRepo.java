package com.rutik.inventory_management.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;

interface WarehouseRepo extends JpaRepository<Warehouse,Long> {

    boolean existsByNameIgnoreCaseAndCodeIgnoreCase(String name, String code);
}
