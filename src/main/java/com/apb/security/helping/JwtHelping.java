package com.apb.security.helping;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class JwtHelping {

  @ExceptionHandler(Exception.class)
  public String handleException(Exception ex) {
    if(ex instanceof BadCredentialsException){
      return "Bad credentials" + ex.getMessage();
    }
    return ex.getMessage();
  }
}
