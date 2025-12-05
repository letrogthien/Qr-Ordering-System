package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.user.dto.UserDTO;
import com.JRobusta.order_system.module.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserDTO toDTO(User entity);

    @Mapping(target = "passwordHash", ignore = true)
    User toEntity(UserDTO dto);
}

