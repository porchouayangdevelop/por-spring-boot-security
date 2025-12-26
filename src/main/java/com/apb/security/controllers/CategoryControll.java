package com.apb.security.controllers;

import com.apb.security.dto.products.CategoryDto;
import com.apb.security.services.CategoriesService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*",maxAge = -1L)
@AllArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryControll {

  private final CategoriesService service;



  @GetMapping("")
  @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
  ResponseEntity<List<CategoryDto>> findAll(@RequestParam(value = "page") Integer page, @RequestParam(value = "pageSize") Integer pageSize) {
    try
    {
      return ResponseEntity.status(HttpStatus.OK).body(service.findAll(PageRequest.of(page, pageSize)));
    }
    catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }
  }

  @PostMapping
  ResponseEntity<Map<String,Object>> create(@RequestBody CategoryDto categoryDto) {
    Map<String,Object> map = new HashMap<>();
   try {
     CategoryDto categoryDto1 = service.save(categoryDto);
     map.put("status",HttpStatus.CREATED);
     map.put("message","category created successfully");
     map.put("data",categoryDto1);
     return ResponseEntity.status(HttpStatus.CREATED).body(map);
   }catch (Exception e) {
     map.put("status",HttpStatus.INTERNAL_SERVER_ERROR);
     map.put("message",e.getMessage());
     return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(map);
   }
  }




}
