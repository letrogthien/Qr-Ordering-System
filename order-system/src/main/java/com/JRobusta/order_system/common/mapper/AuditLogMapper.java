package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.audit.dto.AuditLogDTO;
import com.JRobusta.order_system.module.audit.entity.AuditLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AuditLogMapper {

    @Mapping(source = "store.id", target = "storeId")
    @Mapping(source = "user.id", target = "userId")
    AuditLogDTO toDTO(AuditLog entity);

    @Mapping(source = "storeId", target = "store.id")
    @Mapping(source = "userId", target = "user.id")
    AuditLog toEntity(AuditLogDTO dto);
}

