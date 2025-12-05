package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.session.dto.SessionDTO;
import com.JRobusta.order_system.module.session.entity.Session;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SessionMapper {

    @Mapping(source = "store.id", target = "storeId")
    @Mapping(source = "table.id", target = "tableId")
    SessionDTO toDTO(Session entity);

    @Mapping(source = "storeId", target = "store.id")
    @Mapping(source = "tableId", target = "table.id")
    Session toEntity(SessionDTO dto);
}

