package com.JRobusta.order_system.module.session.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceDTO {
    private String id;
    private String sessionId;
    private String deviceFingerprint;
    private String ip;
    private String userAgent;
    private LocalDateTime lastSeenAt;
    private LocalDateTime createdAt;
}

