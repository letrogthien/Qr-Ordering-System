package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.order.dto.OrderDTO;
import com.JRobusta.order_system.module.order.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    @Mapping(source = "session.id", target = "sessionId")
    @Mapping(source = "table.id", target = "tableId")
    @Mapping(source = "store.id", target = "storeId")
    @Mapping(source = "createdByDevice.id", target = "createdByDeviceId")
    OrderDTO toDTO(Order entity);

    @Mapping(source = "sessionId", target = "session.id")
    @Mapping(source = "tableId", target = "table.id")
    @Mapping(source = "storeId", target = "store.id")
    @Mapping(source = "createdByDeviceId", target = "createdByDevice.id")
    Order toEntity(OrderDTO dto);
}

