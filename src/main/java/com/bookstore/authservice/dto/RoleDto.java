package com.bookstore.authservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RoleDto {
	@NotBlank(message = "Role name must not be blank")
	@Size(min = 3, max = 30, message = "Role name must be between 3 and 30 characters")
	@Pattern(
		regexp = "^[A-Z_]+$",
		message = "Role name must contain only uppercase letters and underscores"
	)
	private String name;
}
