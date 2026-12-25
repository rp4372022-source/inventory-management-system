package com.rutik.inventory_management.warehouse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface ShelfRepo extends JpaRepository<Shelf, Long> {

    @Override
    @EntityGraph(attributePaths = {"warehouse"})
    Page<Shelf> findAll(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {"warehouse"})
    Optional<Shelf> findById(Long id);

    boolean existsByWarehouse_IdAndNameIgnoreCase(Long id, String name);
}
