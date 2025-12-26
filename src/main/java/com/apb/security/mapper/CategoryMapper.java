package com.apb.security.mapper;

import com.apb.security.dto.products.CategoryDto;
import com.apb.security.models.Category;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {

  CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

  Category toEntity(CategoryDto categoryDto);

  CategoryDto toDto(Category category);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  Category partialUpdate(CategoryDto categoryDto, @MappingTarget Category category);
}