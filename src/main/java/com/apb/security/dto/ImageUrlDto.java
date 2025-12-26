package com.apb.security.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * DTO for {@link com.apb.security.models.ImageUrl}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
@Setter
@Getter
public class ImageUrlDto implements Serializable {
  private Long id;
  private String imageUrl;
}