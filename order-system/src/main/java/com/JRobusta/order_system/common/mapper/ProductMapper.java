package com.JRobusta.order_system.common.mapper;

import com.JRobusta.order_system.module.product.dto.ProductDTO;
import com.JRobusta.order_system.module.product.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    @Mapping(source = "store.id", target = "storeId")
    ProductDTO toDTO(Product entity);

    @Mapping(source = "storeId", target = "store.id")
    Product toEntity(ProductDTO dto);
}

