package com.JRobusta.order_system.module.invoice.entity;

import com.JRobusta.order_system.module.order.entity.Order;
import com.JRobusta.order_system.module.store.entity.Store;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoice")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(name = "invoice_number", length = 100)
    private String invoiceNumber;

    @Column(name = "amount_cents", nullable = false)
    private Integer amountCents;

    @Column(length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'VND'")
    private String currency;

    @Column(name = "pdf_url", length = 500)
    private String pdfUrl;

    @Column(name = "issued_at")
    private LocalDateTime issuedAt;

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
    }
}

