package com.bookstore.userservice.dto.role;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(
	name = "Role",
	description = "Schema to hold Role information"
)
@Data
public class GetRoleDto {
	@Schema(
		description = "Primary key for User Roles of Book Store"
	)
	private Integer id;
	
	@Schema(
		description = "User Roles of Book Store"
	)
	private String name;
}
