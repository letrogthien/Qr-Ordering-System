package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.order.dto.OrderItemDTO;
import com.JRobusta.order_system.module.order.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderItemMapper {

    @Mapping(source = "order.id", target = "orderId")
    @Mapping(source = "productVariant.id", target = "productVariantId")
    OrderItemDTO toDTO(OrderItem entity);

    @Mapping(source = "orderId", target = "order.id")
    @Mapping(source = "productVariantId", target = "productVariant.id")
    OrderItem toEntity(OrderItemDTO dto);
}

