package com.rutik.inventory_management.audit;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "entity_audit_log")
public class EntityAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntityType entityType;

    @Column(nullable = false)
    private Long entityId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntityActionType entityActionType;

    @Column(nullable = false)
    private String handler;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime timeStamp;

    public EntityAuditLog(EntityType entityType, Long entityId, EntityActionType entityActionType, String handler) {
        this.entityType = entityType;
        this.entityId = entityId;
        this.entityActionType = entityActionType;
        this.handler = handler;
    }
}
