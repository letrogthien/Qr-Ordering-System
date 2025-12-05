package com.JRobusta.order_system.module.product.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariantDTO {
    private String id;
    private String productId;
    private String sku;
    private String name;
    private Integer priceCents;
    private String currency;
    private Boolean available;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

