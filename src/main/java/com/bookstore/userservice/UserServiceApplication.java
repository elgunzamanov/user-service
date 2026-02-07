package com.bookstore.userservice;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
	info = @Info(
		title = "User microservice REST API Documentation",
		description = "Book Store User microservice REST API Documentation",
		version = "v1",
		contact = @Contact(
			name = "Elgun Zamanov",
			email = "elgunzamanv@gmail.com",
			url = "https://www.bookstore.com"
		),
		license = @License(
			name = "Apache 2.0",
			url = "https://www.bookstore.com"
		)
	),
	externalDocs = @ExternalDocumentation(
		description = "Book Store User microservice REST API Documentation",
		url = "https://www.bookstore.com/swagger-ui.html"
	)
)
public class UserServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}
}
