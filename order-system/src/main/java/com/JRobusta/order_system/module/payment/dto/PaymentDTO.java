package com.JRobusta.order_system.module.payment.dto;

import com.JRobusta.order_system.common.enums.PaymentMethod;
import com.JRobusta.order_system.common.enums.PaymentStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {
    private String id;
    private String orderId;
    private String storeId;
    private PaymentMethod method;
    private Integer amountCents;
    private String currency;
    private PaymentStatus status;
    private String metadata;
    private LocalDateTime paidAt;
    private LocalDateTime createdAt;
}

