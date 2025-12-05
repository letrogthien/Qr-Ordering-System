package com.JRobusta.order_system.module.invoice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceDTO {
    private String id;
    private String orderId;
    private String storeId;
    private String invoiceNumber;
    private Integer amountCents;
    private String currency;
    private String pdfUrl;
    private LocalDateTime issuedAt;
    private LocalDateTime createdAt;
}

