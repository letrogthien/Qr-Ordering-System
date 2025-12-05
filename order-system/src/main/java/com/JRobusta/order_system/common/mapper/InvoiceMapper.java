package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.invoice.dto.InvoiceDTO;
import com.JRobusta.order_system.module.invoice.entity.Invoice;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface InvoiceMapper {

    @Mapping(source = "order.id", target = "orderId")
    @Mapping(source = "store.id", target = "storeId")
    InvoiceDTO toDTO(Invoice entity);

    @Mapping(source = "orderId", target = "order.id")
    @Mapping(source = "storeId", target = "store.id")
    Invoice toEntity(InvoiceDTO dto);
}

