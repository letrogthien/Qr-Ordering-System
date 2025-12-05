package com.JRobusta.order_system.module.product.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "product_variant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariant {

    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(length = 100)
    private String sku;

    private String name;

    @Column(name = "price_cents", nullable = false)
    private Integer priceCents;

    @Column(length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'VND'")
    private String currency;

    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean available;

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
        if (currency == null) {
            currency = "VND";
        }
        if (available == null) {
            available = true;
        }
    }
}

