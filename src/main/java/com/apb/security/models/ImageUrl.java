package com.apb.security.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "imageUrl")
@Getter
@Setter

public class ImageUrl {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id", nullable = false)
  private Long id;

  @Column(name = "image_url")
  private String imageUrl;

  @Column(name = "created_at")
  @CreationTimestamp
  private java.util.Date createdAt;

  @Column(name = "updated_at")
  @UpdateTimestamp
  private java.util.Date updatedAt;

}