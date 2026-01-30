package com.bookstore.authservice.dto;

import com.bookstore.authservice.entities.Role;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class UserDto {
	private Long id;
	private String email;
	private Set<Role> roles = new HashSet<>();
}
