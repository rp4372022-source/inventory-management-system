package com.rutik.inventory_management.inventory;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

interface InventoryRepo extends JpaRepository<Inventory, Long> {
    List<Inventory> findByShelf_Id(Long shelfId);
}
