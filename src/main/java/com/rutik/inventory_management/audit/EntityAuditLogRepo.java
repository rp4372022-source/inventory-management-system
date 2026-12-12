package com.rutik.inventory_management.audit;

import org.springframework.data.jpa.repository.JpaRepository;

interface EntityAuditLogRepo extends JpaRepository<EntityAuditLog, Long> {
}
