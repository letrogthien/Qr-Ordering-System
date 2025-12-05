package com.JRobusta.order_system.module.store.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreUserDTO {
    private String id;
    private String storeId;
    private String userId;
    private String roleId;
    private Boolean active;
    private LocalDateTime createdAt;
}

