package com.blooddonation.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
		"com.blooddonation.backend",
		"com.blooddonation.backend.controller",
		"com.blooddonation.backend.service",
		"com.blooddonation.backend.repository",
		"com.blooddonation.backend.security"
})
public class BackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
}