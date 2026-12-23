package com.rutik.inventory_management.inventory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

interface InventoryRepo extends JpaRepository<Inventory, Long> {
    List<Inventory> findByShelf_Id(Long shelfId);

    @Override
    @EntityGraph(
            attributePaths = {
                    "shelf",
                    "shelf.warehouse",
                    "item",
                    "item.supplier",
                    "item.category"
            }
    )
    Page<Inventory> findAll(Pageable pageable);
}
