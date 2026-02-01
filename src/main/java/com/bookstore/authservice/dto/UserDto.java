package com.bookstore.authservice.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UserDto {
	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private Boolean isVerified;
	private Set<RoleDto> roles;
}
