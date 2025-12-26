package com.apb.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
//@EntityScan("com.apb.security.models")
public class ApbSecurityServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApbSecurityServiceApplication.class, args);
	}




}
