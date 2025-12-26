package com.apb.security.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.*;

@Entity
@Table(name = "category")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Category {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  @Column(name = "category")
  private String category;

  @Column(name = "description")
  private String description;

  @CreationTimestamp
  @Column(name = "created_at")
  private Date createdAt;

  @CreationTimestamp
  @Column(name = "updated_at")
  private Date updatedAt;

}