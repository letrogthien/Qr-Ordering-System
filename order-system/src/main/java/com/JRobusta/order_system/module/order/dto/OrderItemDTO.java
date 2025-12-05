package com.JRobusta.order_system.module.order.dto;

import com.JRobusta.order_system.common.enums.OrderItemStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemDTO {
    private String id;
    private String orderId;
    private String productVariantId;
    private Integer quantity;
    private String note;
    private OrderItemStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

