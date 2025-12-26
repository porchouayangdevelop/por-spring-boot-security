package com.apb.security.dto.products;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.apb.security.models.Products}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductsDto implements Serializable {
  private Long id;
  private String name;
  private String description;
  private Double price;
  private Integer quantity;
  private Date createdAt;
  private Date updatedAt;
  private Long categoryId;
}