package com.bookstore.userservice.dto.role;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(
	name = "Role",
	description = "Schema to hold Role information"
)
@Data
public class RoleDto {
	@Schema(
		description = "User Roles of Book Store", example = "PUBLISHER"
	)
	@NotBlank(message = "Role name must not be blank")
	@Size(min = 3, max = 30, message = "Role name must be between 3 and 30 characters")
	@Pattern(
		regexp = "^[A-Z_]+$",
		message = "Role name must contain only uppercase letters and underscores"
	)
	private String name;
}
