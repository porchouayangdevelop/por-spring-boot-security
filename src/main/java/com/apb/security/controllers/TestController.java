package com.apb.security.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/test")
public class TestController {

  @GetMapping("")
  public String test() {
    return "public Content";
  }

  @PostMapping("/user")
  @PreAuthorize("hasRole('ROLE_MODERATOR') or hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
  public String test2() {
    return "test2";
  }

  @PostMapping("/mod")
  @PreAuthorize("hasRole('ROLE_MODERATOR')")
  public String modTest() {
    return "Moderator board test";
  }

  @PostMapping("/admin")
  @PreAuthorize("hasRole('ROLE_ADMIN')")
  public String adminTest() {
    return "Admin board test";
  }

  @PostMapping("/users")
  @PreAuthorize("hasRole('ROLE_USER')")
  public String userTest() {
    return "User board test";
  }
}
