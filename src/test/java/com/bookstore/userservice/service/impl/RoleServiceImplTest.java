package com.bookstore.userservice.service.impl;

import com.bookstore.userservice.constant.UserRole;
import com.bookstore.userservice.dto.role.GetRoleDto;
import com.bookstore.userservice.entity.Role;
import com.bookstore.userservice.mapper.RoleMapper;
import com.bookstore.userservice.repository.RoleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoleServiceImplTest {
	@Mock
	private RoleRepository roleRepository;
	
	@Mock
	private RoleMapper roleMapper;
	
	@InjectMocks
	private RoleServiceImpl roleService;
	
	@Test
	void getAllRoles_shouldReturnListOfRoles_excludingAdmin() {
		Role userRole = new Role();
		userRole.setName(UserRole.USER.toString());
		
		Role editorRole = new Role();
		editorRole.setName("EDITOR");
		
		List<Role> mockRoles = List.of(userRole, editorRole);
		
		GetRoleDto userDto = new GetRoleDto();
		userDto.setName(UserRole.USER.toString());
		
		GetRoleDto editorDto = new GetRoleDto();
		editorDto.setName("EDITOR");
		
		List<GetRoleDto> mockDtos = List.of(userDto, editorDto);
		
		when(roleRepository.findByNameNot(UserRole.ADMIN.toString())).thenReturn(mockRoles);
		when(roleMapper.toRoleDtos(mockRoles)).thenReturn(mockDtos);
		
		List<GetRoleDto> result = roleService.getAllRoles();
		
		assertNotNull(result);
		assertEquals(2, result.size());
		assertEquals(UserRole.USER.toString(), result.getFirst().getName());
		
		verify(roleRepository, times(1)).findByNameNot(UserRole.ADMIN.toString());
		verify(roleMapper, times(1)).toRoleDtos(mockRoles);
	}
	
	@Test
	void getAllRoles_shouldReturnEmptyList_whenNoRolesFound() {
		when(roleRepository.findByNameNot(UserRole.ADMIN.toString())).thenReturn(List.of());
		when(roleMapper.toRoleDtos(anyList())).thenReturn(List.of());
		
		List<GetRoleDto> result = roleService.getAllRoles();
		
		assertTrue(result.isEmpty());
		verify(roleRepository).findByNameNot(UserRole.ADMIN.toString());
	}
}
