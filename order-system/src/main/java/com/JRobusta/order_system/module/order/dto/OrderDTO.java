package com.JRobusta.order_system.module.order.dto;

import com.JRobusta.order_system.common.enums.OrderStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private String id;
    private String sessionId;
    private String tableId;
    private String storeId;
    private String createdByDeviceId;
    private OrderStatus status;
    private String note;
    private LocalDateTime submittedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

