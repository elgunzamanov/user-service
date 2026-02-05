package com.bookstore.userservice.dto;

import lombok.Data;

import java.util.Set;

@Data
public class AuthUserDto {
	private String email;
	private String passwordHash;
	private Set<RoleDto> roles;
}
