package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.session.dto.DeviceDTO;
import com.JRobusta.order_system.module.session.entity.Device;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DeviceMapper {

    @Mapping(source = "session.id", target = "sessionId")
    DeviceDTO toDTO(Device entity);

    @Mapping(source = "sessionId", target = "session.id")
    @Mapping(target = "tokenHash", ignore = true)
    Device toEntity(DeviceDTO dto);
}

