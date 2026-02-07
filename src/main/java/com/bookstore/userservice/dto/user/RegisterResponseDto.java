package com.bookstore.userservice.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
	name = "User Registration",
	description = "Schema to hold User Registration information"
)
@Data
public class RegisterResponseDto {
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
}
