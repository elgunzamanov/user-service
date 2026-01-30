package com.bookstore.authservice.dto;

import com.bookstore.authservice.entities.User;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class RoleDto {
	private Integer id;
	private String name;
	private Set<User> users = new HashSet<>();
}
