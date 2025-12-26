package com.apb.security.services;

import com.apb.security.dto.products.CategoryDto;
import com.apb.security.mapper.CategoryMapper;
import com.apb.security.models.Category;
import com.apb.security.repositories.CategoryRepository;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Log4j2
public class CategoriesService {


  CategoryRepository repository;


  public Optional<CategoryDto> findById(Long id) {
    Category category = repository.findById(id).get();
    if (category == null) {
      return Optional.empty();
    }
    return Optional.of(CategoryMapper.INSTANCE.toDto(category));

  }

  public List<CategoryDto> findAll(PageRequest pageRequest){
    List<Category> category = repository.findAll();
    return category.stream().map(CategoryMapper.INSTANCE::toDto).toList();
  }

  public CategoryDto save(CategoryDto categoryDto) {
    Category category = CategoryMapper.INSTANCE.toEntity(categoryDto);
    category = repository.save(category);
    return CategoryMapper.INSTANCE.toDto(category);
  }
}
