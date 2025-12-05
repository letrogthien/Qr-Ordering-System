package com.JRobusta.order_system.module.order.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemSnapshotDTO {
    private String id;
    private String orderItemId;
    private String productName;
    private String variantName;
    private Integer priceCents;
    private String currency;
    private LocalDateTime createdAt;
}

