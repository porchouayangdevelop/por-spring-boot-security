package com.apb.security.mapper;

import com.apb.security.dto.products.ProductsDto;
import com.apb.security.models.Products;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductsMapper {
  ProductsMapper INSTANCE = Mappers.getMapper(ProductsMapper.class);

  Products toEntity(ProductsDto productsDto);

  ProductsDto toDto(Products products);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  Products partialUpdate(ProductsDto productsDto, @MappingTarget Products products);
}