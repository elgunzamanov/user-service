package com.bookstore.userservice.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Schema(
	name = "User Registration",
	description = "Schema to hold User Registration information"
)
@Data
public final class SignUpRequest {
	@Schema(
		description = "User First Name in Book Store", example = "Elgun"
	)
	@NotBlank(message = "First name is required")
	@Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
	private String firstName;
	
	@Schema(
		description = "User Last Name in Book Store", example = "Zamanov"
	)
	@NotBlank(message = "Last name is required")
	@Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
	private String lastName;
	
	@Schema(
		description = "User Email Address in Book Store", example = "elgunzamanv@gmail.com"
	)
	@NotBlank(message = "Email is required")
	@Email(message = "Email format is invalid")
	@Size(max = 150, message = "Email must not exceed 150 characters")
	private String email;
	
	@Schema(
		description = "User Password in Book Store", example = "A9#qT7!vX2L@KpM$Z4eW"
	)
	@NotBlank(message = "Password is required")
	@Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
	@Pattern(
		regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).+$",
		message = "Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character (@$!%*?&)"
	)
	@Pattern(
		regexp = "^(?!.*\\s).*$",
		message = "Password must not contain spaces"
	)
	private String password;
	
	@Schema(
		description = "Whether the user accepted Terms and Conditions",
		example = "true"
	)
	@AssertTrue(message = "You must accept Terms and Conditions")
	private Boolean acceptTerms;
}
