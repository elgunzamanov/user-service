package com.bookstore.userservice.service.impl;

import com.bookstore.userservice.constant.UserRole;
import com.bookstore.userservice.constant.ErrorMessage;
import com.bookstore.userservice.dto.AuthUserDto;
import com.bookstore.userservice.dto.UserDto;
import com.bookstore.userservice.entity.Role;
import com.bookstore.userservice.entity.User;
import com.bookstore.userservice.exception.RoleNotFoundException;
import com.bookstore.userservice.exception.UserNotFoundException;
import com.bookstore.userservice.mapper.UserMapper;
import com.bookstore.userservice.repository.RoleRepository;
import com.bookstore.userservice.repository.UserRepository;
import com.bookstore.userservice.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final UserMapper userMapper;
	private final AuditorAware<String> auditorAware;
	
	@Override
	public UserDto getUser(Long id) {
		User user = userRepository
			.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(
				"User with id: " + id + " not found"
			));
		
		return userMapper.toDto(user);
	}
	
	@Override
	public AuthUserDto getUser(String email) {
		User user = userRepository
			.findByEmail(email)
			.orElseThrow(() -> new UserNotFoundException(
				ErrorMessage.INVALID_CREDENTIALS.getMessage()
			));
		
		return userMapper.toAuthDto(user);
	}
	
	@Override
	public void updateUser(Long id, UserDto userDto) {
		if (Objects.isNull(userDto)) {
			throw new IllegalArgumentException("User can't be empty");
		}
		
		User user = userRepository
			.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(
				"User not found with ID: " + id
			));
		
		userMapper.toEntity(userDto, user);
		
		if (Objects.nonNull(userDto.getRoles())) {
			Set<Role> newRoles = userDto.getRoles().stream()
				.map(roleDto -> roleRepository
					.findByName(roleDto.getName().toUpperCase())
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
		user.setDeletedBy(auditorAware.getCurrentAuditor().orElse("Anonymous"));
		
		userRepository.save(user);
	}
}
