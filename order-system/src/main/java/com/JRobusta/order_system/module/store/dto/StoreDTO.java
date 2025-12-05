package com.JRobusta.order_system.module.store.dto;

import com.JRobusta.order_system.common.enums.StoreStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreDTO {
    private String id;
    private String name;
    private String address;
    private String phone;
    private StoreStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

