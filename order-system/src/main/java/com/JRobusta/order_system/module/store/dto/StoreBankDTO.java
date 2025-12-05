package com.JRobusta.order_system.module.store.dto;

import com.JRobusta.order_system.common.enums.BankAccountStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreBankDTO {
    private String id;
    private String storeId;
    private String bankCode;
    private String accountNumber;
    private String accountName;
    private BankAccountStatus status;
    private LocalDateTime verifiedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

