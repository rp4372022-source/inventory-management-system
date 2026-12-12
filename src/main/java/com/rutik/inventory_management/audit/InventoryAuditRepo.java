package com.rutik.inventory_management.audit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface InventoryAuditRepo extends JpaRepository<InventoryAudit, Long> {
}
