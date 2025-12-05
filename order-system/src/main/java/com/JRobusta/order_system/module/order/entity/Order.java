package com.JRobusta.order_system.module.order.entity;

import com.JRobusta.order_system.common.enums.OrderStatus;
import com.JRobusta.order_system.module.session.entity.Device;
import com.JRobusta.order_system.module.session.entity.Session;
import com.JRobusta.order_system.module.store.entity.Store;
import com.JRobusta.order_system.module.table.entity.StoreTable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "order_t")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "table_id", nullable = false)
    private StoreTable table;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_device")
    private Device createdByDevice;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('DRAFT','SUBMITTED','PREPARING','SERVED','PAID','CANCELLED') DEFAULT 'DRAFT'")
    private OrderStatus status;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        if (status == null) {
            status = OrderStatus.DRAFT;
        }
    }
}

