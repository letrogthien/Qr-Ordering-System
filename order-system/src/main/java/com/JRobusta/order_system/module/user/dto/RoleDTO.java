package com.JRobusta.order_system.module.user.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleDTO {
    private String id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
}

