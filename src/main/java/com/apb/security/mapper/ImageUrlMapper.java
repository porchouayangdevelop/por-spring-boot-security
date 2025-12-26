package com.apb.security.mapper;

import com.apb.security.dto.ImageUrlDto;
import com.apb.security.models.ImageUrl;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface ImageUrlMapper {

  ImageUrlMapper INSTANCE = Mappers.getMapper(ImageUrlMapper.class);

  ImageUrl toEntity(ImageUrlDto imageUrlDto);

  ImageUrlDto toDto(ImageUrl imageUrl);


  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  ImageUrl partialUpdate(ImageUrlDto imageUrlDto, @MappingTarget ImageUrl imageUrl);
}