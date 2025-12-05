package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.order.dto.OrderItemSnapshotDTO;
import com.JRobusta.order_system.module.order.entity.OrderItemSnapshot;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderItemSnapshotMapper {

    @Mapping(source = "orderItem.id", target = "orderItemId")
    OrderItemSnapshotDTO toDTO(OrderItemSnapshot entity);

    @Mapping(source = "orderItemId", target = "orderItem.id")
    OrderItemSnapshot toEntity(OrderItemSnapshotDTO dto);
}

