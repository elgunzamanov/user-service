package com.bookstore.userservice.dto.user;

import com.bookstore.userservice.dto.role.RoleDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Set;

@Schema(
	name = "User",
	description = "Schema to hold User information"
)
@Data
public class GetUserDto {
	@Schema(
		description = "Primary key for users in Book Store"
	)
	private Long id;
	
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
		description = "User Verified or not in Book Store"
	)
	private Boolean isVerified;
	
	@Schema(
		description = "User Enabled or not in Book Store"
	)
	private Boolean isEnabled;
	
	@Schema(
		description = "User Roles in Book Store"
	)
	private Set<RoleDto> roles;
}
