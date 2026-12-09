package com.rutik.inventory_management.warehouse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface WarehouseRepo extends JpaRepository<Warehouse,Long> {
    boolean existsByName(String name);
    boolean existsByCode(String code);
}
