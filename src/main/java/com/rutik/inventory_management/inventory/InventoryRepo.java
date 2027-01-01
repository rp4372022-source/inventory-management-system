package com.rutik.inventory_management.inventory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

interface InventoryRepo extends JpaRepository<Inventory, Long> {
    List<Inventory> findByShelf_Id(Long shelfId);

    @Override
    @EntityGraph(
            attributePaths = {
                    "shelf",
                    "shelf.warehouse",
                    "shelf.warehouse.category",
                    "item",
                    "item.supplier",
                    "item.subCategory"
            }
    )
    Page<Inventory> findAll(Pageable pageable);

    @Override
    @EntityGraph(
            attributePaths = {
                    "shelf",
                    "shelf.warehouse",
                    "shelf.warehouse.category",
                    "item",
                    "item.supplier",
                    "item.subCategory"
            }
    )
    Optional<Inventory> findById(Long id);

    boolean existsByItem_IdAndShelf_Id(Long itemId, Long shelfId);

    List<Inventory> findAllByItemId(Long itemId);
}
