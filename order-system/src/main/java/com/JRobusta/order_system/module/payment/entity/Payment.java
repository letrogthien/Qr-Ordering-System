package com.JRobusta.order_system.module.payment.entity;

import com.JRobusta.order_system.common.enums.PaymentMethod;
import com.JRobusta.order_system.common.enums.PaymentStatus;
import com.JRobusta.order_system.module.order.entity.Order;
import com.JRobusta.order_system.module.store.entity.Store;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('CASH','VIETQR','THIRD_PARTY')")
    private PaymentMethod method;

    @Column(name = "amount_cents", nullable = false)
    private Integer amountCents;

    @Column(length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'VND'")
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "ENUM('PENDING','COMPLETED','FAILED') DEFAULT 'PENDING'")
    private PaymentStatus status;

    @Column(columnDefinition = "JSON")
    private String metadata;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        if (currency == null) {
            currency = "VND";
        }
        if (status == null) {
            status = PaymentStatus.PENDING;
        }
    }
}

