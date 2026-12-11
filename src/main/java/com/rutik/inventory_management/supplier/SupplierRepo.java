package com.rutik.inventory_management.supplier;

import org.springframework.data.jpa.repository.JpaRepository;

interface SupplierRepo extends JpaRepository<Supplier, Long> {

    boolean existsByEmail(String email);
}
