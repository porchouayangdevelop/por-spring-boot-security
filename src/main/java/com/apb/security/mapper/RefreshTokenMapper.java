package com.apb.security.mapper;

import com.apb.security.dto.RefreshTokenDto;
import com.apb.security.models.RefreshToken;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface RefreshTokenMapper {

  RefreshTokenMapper INSTANCE = Mappers.getMapper(RefreshTokenMapper.class);
  RefreshToken toEntity(RefreshTokenDto refreshTokenDto);

  RefreshTokenDto toDto(RefreshToken refreshToken);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  RefreshToken partialUpdate(RefreshTokenDto refreshTokenDto, @MappingTarget RefreshToken refreshToken);
}