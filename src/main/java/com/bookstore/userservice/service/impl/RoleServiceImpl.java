package com.bookstore.userservice.service.impl;

import com.bookstore.userservice.constant.UserRole;
import com.bookstore.userservice.dto.role.GetRoleDto;
import com.bookstore.userservice.entity.Role;
import com.bookstore.userservice.mapper.RoleMapper;
import com.bookstore.userservice.repository.RoleRepository;
import com.bookstore.userservice.service.IRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements IRoleService {
	private final RoleMapper roleMapper;
	private final RoleRepository roleRepository;
	
	@Override
	public List<GetRoleDto> getAllRoles() {
		List<Role> roles = roleRepository.findByNameNot(UserRole.ADMIN.toString());
		return roleMapper.toRoleDtos(roles);
	}
}
