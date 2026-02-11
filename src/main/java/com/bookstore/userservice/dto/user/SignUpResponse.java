package com.bookstore.userservice.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(
	name = "User Registration",
	description = "Schema to hold User Registration information"
)
@Data
public class SignUpResponse {
	@Schema(
		description = "User First Name in Book Store"
	)
	private String firstName;
	
	@Schema(
		description = "User Last Name in Book Store"
	)
	private String lastName;
	
	@Schema(
		description = "User Email Address in Book Store"
	)
	private String email;
	
	@Schema(
		description = "User Verification Token Expire Time in Book Store when Sign Up"
	)
	private LocalDateTime verificationTokenExpiresAt;
}
