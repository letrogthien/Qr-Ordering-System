package com.JRobusta.order_system.module.user.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private String id;
    private String email;
    private String phone;
    private String fullName;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

