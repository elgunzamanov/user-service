package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.role.GetRoleDto;

import java.util.List;

/**
 * Service interface for managing roles.
 * Provides methods to retrieve roles available in the system.
 */
public interface RoleService {
	
	/**
	 * Retrieves a list of all roles in the system.
	 *
	 * @return a list of GetRoleDto representing all roles
	 */
	List<GetRoleDto> getAllRoles();
}
