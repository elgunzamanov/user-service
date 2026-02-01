package com.bookstore.authservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
	name = "User Registration",
	description = "Schema to hold User Registration information"
)
@Data
public class UserRegisterDto {
	@Schema(
		description = "User First Name in Book Store", example = "Elgun"
	)
	private String firstName;
	
	@Schema(
		description = "User Last Name in Book Store", example = "Zamanov"
	)
	private String lastName;
	
	@Schema(
		description = "User Email Address in Book Store", example = "elgunzamanv@gmail.com"
	)
	private String email;
	
	@Schema(
		description = "User Password in Book Store", example = "A9#qT7!vX2L@KpM$Z4eW"
	)
	private String password;
}
