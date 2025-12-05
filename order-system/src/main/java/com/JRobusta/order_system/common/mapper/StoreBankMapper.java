package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.store.dto.StoreBankDTO;
import com.JRobusta.order_system.module.store.entity.StoreBank;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StoreBankMapper {

    @Mapping(source = "store.id", target = "storeId")
    StoreBankDTO toDTO(StoreBank entity);

    @Mapping(source = "storeId", target = "store.id")
    StoreBank toEntity(StoreBankDTO dto);
}

