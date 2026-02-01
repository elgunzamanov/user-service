package com.bookstore.authservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Schema(
	name = "User",
	description = "Schema to hold User information"
)
@Data
public class UserDto {
	@Schema(
		description = "Primary key for Users"
	)
	private Long id;
	
	@Schema(
		description = "User First Name in Book Store", example = "Elgun"
	)
	@NotBlank(message = "First name must not be blank")
	@Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
	private String firstName;
	
	@Schema(
		description = "User Last Name in Book Store", example = "Zamanov"
	)
	@NotBlank(message = "Last name must not be blank")
	@Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
	private String lastName;
	
	@Schema(
		description = "User Email Address in Book Store", example = "elgunzamanv@gmail.com"
	)
	@NotBlank(message = "Email must not be blank")
	@Email(message = "Email format is invalid")
	@Size(max = 150, message = "Email must not exceed 150 characters")
	private String email;
	
	@Schema(
		description = "User Verified or not in Book Store", example = "true"
	)
	@NotNull(message = "Verification status must be provided")
	private Boolean isVerified;
	
	@Schema(
		description = "User Roles in Book Store"
	)
	@NotNull(message = "Roles must be provided")
	@Size(min = 1, message = "User must have at least one role")
	@Valid
	private Set<RoleDto> roles;
}
