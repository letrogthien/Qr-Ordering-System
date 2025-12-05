package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.store.dto.StoreDTO;
import com.JRobusta.order_system.module.store.entity.Store;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StoreMapper {
    StoreDTO toDTO(Store entity);
    Store toEntity(StoreDTO dto);
}

