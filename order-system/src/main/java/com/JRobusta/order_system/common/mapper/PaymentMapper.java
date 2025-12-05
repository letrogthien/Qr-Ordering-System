package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.payment.dto.PaymentDTO;
import com.JRobusta.order_system.module.payment.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PaymentMapper {

    @Mapping(source = "order.id", target = "orderId")
    @Mapping(source = "store.id", target = "storeId")
    PaymentDTO toDTO(Payment entity);

    @Mapping(source = "orderId", target = "order.id")
    @Mapping(source = "storeId", target = "store.id")
    Payment toEntity(PaymentDTO dto);
}

