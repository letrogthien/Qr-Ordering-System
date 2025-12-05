package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.table.dto.StoreTableDTO;
import com.JRobusta.order_system.module.table.entity.StoreTable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StoreTableMapper {

    @Mapping(source = "store.id", target = "storeId")
    StoreTableDTO toDTO(StoreTable entity);

    @Mapping(source = "storeId", target = "store.id")
    @Mapping(target = "pinHash", ignore = true)
    StoreTable toEntity(StoreTableDTO dto);
}

