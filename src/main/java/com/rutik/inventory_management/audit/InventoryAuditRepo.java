package com.rutik.inventory_management.audit;

import org.springframework.data.jpa.repository.JpaRepository;

interface InventoryAuditRepo extends JpaRepository<InventoryAudit, Long> {
}
