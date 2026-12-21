package com.rutik.inventory_management.audit;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter // no getter as record should be immutable
@NoArgsConstructor
@Entity
@Table(name = "inventory_audit_log")
public class InventoryAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String handler;

    @Column(nullable = false)
    private Long inventoryId;

    @Column(nullable = false)
    private Long itemId;

    @Column(nullable = false)
    private String itemName;

    @Column(nullable = false)
    private Long shelfId;

    @Column(nullable = false)
    private String shelfName;

    @Column(nullable = false)
    private Long warehouseId;

    @Column(nullable = false)
    private String warehouseName;

    @Enumerated(EnumType.STRING) //saves like string (default it saves in ORDINAL -> nums)
    @Column(nullable = false)
    private AuditActionType auditActionType;

    @Column(nullable = false)
    private Long oldQuantity;

    @Column(nullable = false)
    private Long newQuantity;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public InventoryAudit(
            String handler,
            Long inventoryId,
            Long itemId,
            String itemName,
            Long shelfId,
            String shelfName,
            Long warehouseId,
            String warehouseName,
            AuditActionType auditActionType,
            Long oldQuantity,
            Long newQuantity
    ) {
        this.handler = handler;
        this.inventoryId = inventoryId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.shelfId = shelfId;
        this.shelfName = shelfName;
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.auditActionType = auditActionType;
        this.oldQuantity = oldQuantity;
        this.newQuantity = newQuantity;
    }
}
