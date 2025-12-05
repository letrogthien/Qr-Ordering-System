package com.JRobusta.order_system.module.table.dto;

import com.JRobusta.order_system.common.enums.TableStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreTableDTO {
    private String id;
    private String storeId;
    private String code;
    private String name;
    private Boolean pinEnabled;
    private TableStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

