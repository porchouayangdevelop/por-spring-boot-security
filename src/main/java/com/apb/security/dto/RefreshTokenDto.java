package com.apb.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.apb.security.models.RefreshToken}
 */
@Value
@Data
@AllArgsConstructor
@SuppressWarnings("unused")
public class RefreshTokenDto implements Serializable {
  Long id;
  String refreshToken;
  String expirationDate;
}