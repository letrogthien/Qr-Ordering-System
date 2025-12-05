package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.user.dto.RoleDTO;
import com.JRobusta.order_system.module.user.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RoleMapper {
    RoleDTO toDTO(Role entity);
    Role toEntity(RoleDTO dto);
}

