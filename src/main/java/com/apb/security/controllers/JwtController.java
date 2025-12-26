package com.apb.security.controllers;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JwtController {

  @ExceptionHandler(value = {ExpiredJwtException.class})
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public String handleExpiredJwtException(ExpiredJwtException ex, HttpServletResponse response) {
    return "JWT token expired";
  }

  @ExceptionHandler(value = {IllegalArgumentException.class})
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public String handleIllegalArgumentException(IllegalArgumentException ex, HttpServletResponse response) {
    return ex.getMessage();
  }

  @ExceptionHandler(value = {Exception.class})
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public String handleException(Exception ex, HttpServletResponse response) {
    return "INVALID TOKEN:{}" + ex.getMessage();
  }

  @ExceptionHandler(value = {Throwable.class})
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public String handleThrowable(Throwable ex, HttpServletResponse response) {
    return "INTERNAL_SERVER_ERROR :{}" + ex.getMessage();
  }

  @ExceptionHandler(value = {Exception.class})
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public String handleException(Exception ex) {
    return "INTERNAL_SERVER_ERROR :{}" + ex.getMessage();
  }


}
