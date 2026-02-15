package com.bookstore.userservice.dto.user;

import com.bookstore.userservice.dto.role.GetRoleDto;

import java.util.List;

public record UserListProjection(
	Long id,
	String firstName,
	String lastName,
	String email,
	Boolean isVerified,
	Boolean isEnabled,
	List<GetRoleDto> roles
) {}
