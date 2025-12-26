package com.apb.security.controllers;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apb.security.models.ERole;
import com.apb.security.models.Roles;
import com.apb.security.models.Users;
import com.apb.security.payload.request.LoginRequest;
import com.apb.security.payload.request.SignupRequest;
import com.apb.security.payload.response.MessageResponse;
import com.apb.security.payload.response.UserInfoResponse;
import com.apb.security.repositories.RoleRepository;
import com.apb.security.repositories.UserRepository;
import com.apb.security.securities.jwt.JwtUtils;
import com.apb.security.securities.services.UserDetailsImpl;

import lombok.extern.log4j.Log4j2;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/v1/auth")
@Log4j2
public class AuthenticationController {

  @Autowired
  AuthenticationManager authenticationManager;

  @Autowired
  UserRepository userRepository;

  @Autowired
  RoleRepository roleRepository;

  @Autowired
  PasswordEncoder encoder;

  @Autowired
  JwtUtils jwtUtils;

  @PostMapping("/signin")
  public ResponseEntity<?> postMethodName(@RequestBody LoginRequest request) {
    Authentication authentication = authenticationManager
        .authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

    if (authentication.isAuthenticated()) {

      SecurityContextHolder.getContext().setAuthentication(authentication);

      UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

      ResponseCookie cookie = jwtUtils.generateJwtCookie(userDetails);

      java.util.List<?> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
          .collect(Collectors.toList());

      return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(new UserInfoResponse(
          userDetails.getId(), userDetails.getUsername(), userDetails.getEmail(), (List<Roles>) roles));
    } else {
      return ResponseEntity.badRequest().body(new MessageResponse("Error: Username or password is incorrect!"));
    }

  }

  @PostMapping(value = "/signup",consumes = {MediaType.APPLICATION_JSON_VALUE},produces = {MediaType.APPLICATION_JSON_VALUE})
  ResponseEntity<?> signupUser(@RequestBody SignupRequest request) {

    if (userRepository.existsByUsername(request.getUsername())) {
      return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
    }

    if (userRepository.existsByEmail(request.getEmail())) {
      return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already taken!"));
    }

    Users user = new Users(null, request.username, request.email, encoder.encode(request.getPassword()), null);

    Set<String> strRoles = request.getRole();
    Set<Roles> roles = new HashSet<>();

    if (strRoles == null) {
      Roles role = roleRepository.findByName(ERole.ROLE_USER)
          .orElseThrow(() -> new RuntimeException("Error: Role is not found"));
      roles.add(role);
    } else {
      strRoles.forEach(role -> {
        switch (role) {
          case "admin":
            Roles adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                .orElseThrow(() -> new RuntimeException("Error: adminRole is not found"));
            roles.add(adminRole);
            break;

          case "mod":
            Roles modRole = roleRepository.findByName(ERole.ROLE_MODERATOR)
                .orElseThrow(() -> new RuntimeException("Error: modRole is not found"));
            roles.add(modRole);
            break;
          case "editor":
            Roles editorRole = roleRepository.findByName(ERole.ROLE_EDITOR)
                .orElseThrow(() -> new RuntimeException("Error: editorRole is not found"));
            roles.add(editorRole);
            break;
          case "operator":
            Roles operatorRole = roleRepository.findByName(ERole.ROLE_OPERATOR)
                .orElseThrow(() -> new RuntimeException("Error: operatorRole is not found"));
            roles.add(operatorRole);
            break;
          case "guest":
            Roles guestRole = roleRepository.findByName(ERole.ROLE_GUEST)
                .orElseThrow(() -> new RuntimeException("Error: guestRole is not found"));
            roles.add(guestRole);
            break;

          case "staff":
            Roles staffRole = roleRepository.findByName(ERole.ROLE_STAFF)
                .orElseThrow(() -> new RuntimeException("Error: staffRole is not found"));
            roles.add(staffRole);
            break;

          case "supervisor":
            Roles supervisorRole = roleRepository.findByName(ERole.ROLE_SUPERVISOR)
                .orElseThrow(() -> new RuntimeException("Error: supervisorRole is not found"));
            roles.add(supervisorRole);
            break;

          case "partner":
            Roles partnerRole = roleRepository.findByName(ERole.ROLE_PARTNER)
                .orElseThrow(() -> new RuntimeException("Error: partnerRole is not found"));
            roles.add(partnerRole);
            break;

          case "developer":
            Roles developerRole = roleRepository.findByName(ERole.ROLE_DEVELOPER)
                .orElseThrow(() -> new RuntimeException("Error: developerRole is not found"));
            roles.add(developerRole);
            break;

          case "members":
            Roles membersRole = roleRepository.findByName(ERole.ROLE_MEMBERS)
                .orElseThrow(() -> new RuntimeException("Error: membersRole is not found"));
            roles.add(membersRole);
            break;

          case "vendors":
            Roles vendorsRole = roleRepository.findByName(ERole.ROLE_VENDORS)
                .orElseThrow(() -> new RuntimeException("Error: vendorsRole is not found"));
            roles.add(vendorsRole);
            break;

          case "user":
            Roles userRole = roleRepository.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Error: userRole is not found"));
            roles.add(userRole);
            break;

          default:
            log.info("Unknown role type");

        }
      });
    }
    user.setRoles(roles);
    userRepository.save(user);
    return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
  }

  @PostMapping("/signout")
  ResponseEntity<?> logout() {
    ResponseCookie cookie = jwtUtils.getCleanJwtCookie();
    return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString())
        .body(new MessageResponse("You've been signed out!"));
  }

  @PostMapping("/me")
  ResponseEntity<?> getUserInfo() {
    try {
      UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication()
          .getPrincipal();
      java.util.List<?> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
          .collect(Collectors.toList());
      return ResponseEntity.ok(new UserInfoResponse(userDetails.getId(), userDetails.getUsername(),
          userDetails.getEmail(), (List<Roles>) roles));
    } catch (Exception e) {
      return ResponseEntity.status(401).body(new MessageResponse("Error: You are not logged in"));
    }
  }

  @GetMapping("/users")
  @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_MEMBERS')")
  ResponseEntity<?> getAllUsers() {
    List<Users> users = userRepository.findAll();
    return ResponseEntity.ok(users);
  }
}
