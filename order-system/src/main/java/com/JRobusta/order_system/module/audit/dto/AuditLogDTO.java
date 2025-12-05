package com.JRobusta.order_system.module.audit.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLogDTO {
    private Long id;
    private String storeId;
    private String userId;
    private String action;
    private String metadata;
    private String ip;
    private LocalDateTime createdAt;
}

