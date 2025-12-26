package com.apb.security.handleExceptions;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.jsonwebtoken.io.DecodingException;
import org.springframework.http.HttpStatus;

import java.io.IOException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DecodingException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleDecodingException(DecodingException ex) {
		return "JWT decoding error :" + ex.getMessage();
	}

	@ExceptionHandler(value = {ExpiredJwtException.class})
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
  public void handleJwtException(Exception ex, HttpServletResponse response) throws IOException {
    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT token expired");
  }

	@ExceptionHandler(value = {JwtException.class})
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  public void handleException(Exception ex, HttpServletResponse response) throws IOException {
    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid JWT token");
  }
}
