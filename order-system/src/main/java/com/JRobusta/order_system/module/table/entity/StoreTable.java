package com.JRobusta.order_system.module.table.entity;

import com.JRobusta.order_system.common.enums.TableStatus;
import com.JRobusta.order_system.module.store.entity.Store;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "store_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreTable {

    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(length = 50)
    private String code;

    private String name;

    @Column(name = "pin_enabled", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean pinEnabled;

    @Column(name = "pin_hash")
    private String pinHash;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('AVAILABLE','OCCUPIED') DEFAULT 'AVAILABLE'")
    private TableStatus status;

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
        if (pinEnabled == null) {
            pinEnabled = false;
        }
        if (status == null) {
            status = TableStatus.AVAILABLE;
        }
    }
}

