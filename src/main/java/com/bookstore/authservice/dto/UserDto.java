package com.bookstore.authservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class UserDto {
	private Long id;
	
	@NotBlank(message = "First name must not be blank")
	@Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
	private String firstName;
	
	@NotBlank(message = "Last name must not be blank")
	@Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
	private String lastName;
	
	@NotBlank(message = "Email must not be blank")
	@Email(message = "Email format is invalid")
	@Size(max = 150, message = "Email must not exceed 150 characters")
	private String email;
	
	@NotNull(message = "Verification status must be provided")
	private Boolean isVerified;
	
	@NotNull(message = "Roles must be provided")
	@Size(min = 1, message = "User must have at least one role")
	@Valid
	private Set<RoleDto> roles;
}
