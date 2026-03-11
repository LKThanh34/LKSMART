package com.lksmart.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.lksmart.api.dto.product.ProductResponseDTO;
import com.lksmart.api.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.name", target = "categoryName")
    ProductResponseDTO toDTO(Product product);

}