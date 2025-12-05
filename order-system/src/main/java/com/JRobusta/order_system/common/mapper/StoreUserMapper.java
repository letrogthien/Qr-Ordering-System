package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.store.dto.StoreUserDTO;
import com.JRobusta.order_system.module.store.entity.StoreUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StoreUserMapper {

    @Mapping(source = "store.id", target = "storeId")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "role.id", target = "roleId")
    StoreUserDTO toDTO(StoreUser entity);

    @Mapping(source = "storeId", target = "store.id")
    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "roleId", target = "role.id")
    StoreUser toEntity(StoreUserDTO dto);
}

