package com.bookstore.authservice.service.impl;

import com.bookstore.authservice.constant.common.UserRole;
import com.bookstore.authservice.dto.UserDto;
import com.bookstore.authservice.entity.Role;
import com.bookstore.authservice.entity.User;
import com.bookstore.authservice.exception.RoleNotFoundException;
import com.bookstore.authservice.exception.UserNotFoundException;
import com.bookstore.authservice.mapper.UserMapper;
import com.bookstore.authservice.repository.RoleRepository;
import com.bookstore.authservice.repository.UserRepository;
import com.bookstore.authservice.service.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final UserMapper userMapper;
	
	@Override
	public UserDto getUser(Long id) {
		User user = userRepository.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(
				"User with id: " + id + " not found."
			));
		
		return userMapper.toDto(user);
	}
	
	@Override
	public void updateUser(Long id, UserDto userDto) {
		if (Objects.isNull(userDto)) {
			throw new IllegalArgumentException("User can't be empty.");
		}
		
		User user = userRepository.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(
				"User not found with ID: " + id
			));
		
		userMapper.toEntity(userDto, user);
		
		if (Objects.nonNull(userDto.getRoles())) {
			Set<Role> newRoles = userDto.getRoles().stream()
				.map(roleDto -> roleRepository
					.findByName(roleDto.getName())
					.orElseThrow(() -> new RoleNotFoundException("Role not found: " + roleDto.getName()))
				)
				.collect(Collectors.toSet());
			user.setRoles(newRoles);
		}
		
		userRepository.save(user);
	}
	
	@Override
	public void deleteUser(Long id) {
		User user = userRepository
			.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
		
		user.setDeletedAt(LocalDateTime.now());
		userRepository.save(user);
	}
}
