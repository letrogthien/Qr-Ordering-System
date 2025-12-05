package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.product.dto.ProductVariantDTO;
import com.JRobusta.order_system.module.product.entity.ProductVariant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductVariantMapper {

    @Mapping(source = "product.id", target = "productId")
    ProductVariantDTO toDTO(ProductVariant entity);

    @Mapping(source = "productId", target = "product.id")
    ProductVariant toEntity(ProductVariantDTO dto);
}

