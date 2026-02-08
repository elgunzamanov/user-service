package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.role.GetRoleDto;

import java.util.List;

public interface IRoleService {
	List<GetRoleDto> getAllRoles();
}
