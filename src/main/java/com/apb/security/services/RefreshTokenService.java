package com.apb.security.services;

import com.apb.security.dto.RefreshTokenDto;
import com.apb.security.models.RefreshToken;
import com.apb.security.repositories.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RefreshTokenService {

  @Autowired
  RefreshTokenRepository repository;

}
