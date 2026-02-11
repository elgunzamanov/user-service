package com.bookstore.userservice.service.impl;

import com.bookstore.userservice.constant.UserRole;
import com.bookstore.userservice.dto.auth.VerificationTokenRequest;
import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.entity.Role;
import com.bookstore.userservice.entity.User;
import com.bookstore.userservice.exception.*;
import com.bookstore.userservice.mapper.UserMapper;
import com.bookstore.userservice.repository.RoleRepository;
import com.bookstore.userservice.repository.UserRepository;
import com.bookstore.userservice.security.util.SanitizationUtil;
import com.bookstore.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static com.bookstore.userservice.constant.ErrorMessage.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final UserMapper userMapper;
	private final AuditorAware<String> auditorAware;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	public SignUpResponse createUser(SignUpRequest signUpRequest) {
		if (Boolean.FALSE.equals(signUpRequest.getAcceptTerms())) {
			throw new NotAcceptedTermsException(TERMS_NOT_ACCEPTED.getMessage());
		}
		
		String sanitizedEmail = SanitizationUtil.sanitize(signUpRequest.getEmail()).toLowerCase();
		signUpRequest.setEmail(sanitizedEmail);
		
		if (userRepository.existsByEmail(sanitizedEmail)) {
			throw new UserAlreadyExistsException(EMAIL_ALREADY_SIGNED_UP.getMessage());
		}
		
		Role userRole = roleRepository.findByName(UserRole.USER.toString())
			.orElseThrow(() -> new RoleNotFoundException(DEFAULT_ROLE_NOT_FOUND.getMessage()));
		
		User user = userMapper.toEntity(signUpRequest);
		user.setEmail(sanitizedEmail);
		user.setPasswordHash(passwordEncoder.encode(signUpRequest.getPassword()));
		user.setAcceptTermsAt(LocalDateTime.now());
		user.setRoles(Set.of(userRole));
		
		User savedUser = userRepository.save(user);
		return userMapper.toSignUpDto(savedUser);
	}
	
	@Override
	public GetUserDto getUser(Long id) {
		User user = userRepository
			.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(
				"User with id: " + id + " not found"
			));
		
		return userMapper.toUserDto(user);
	}
	
	@Override
	public UserAuthInfo getUser(String email) {
		User user = userRepository
			.findByEmail(email)
			.orElseThrow(() -> new UserNotFoundException(
				INVALID_CREDENTIALS.getMessage()
			));
		
		return userMapper.toAuthDto(user);
	}
	
	@Override
	public void updateVerificationToken(VerificationTokenRequest verificationTokenRequest) {
		User user = userRepository
			.findByEmail(verificationTokenRequest.email())
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		user.setVerificationToken(verificationTokenRequest.token());
		user.setVerificationTokenExpiresAt(verificationTokenRequest.expiresAt());
		userRepository.save(user);
	}
	
	public SignUpResponse getUserByVerificationToken(String verificationToken) {
		User user = userRepository.findByVerificationToken(verificationToken)
			.orElseThrow(() -> new InvalidVerificationToken(INVALID_VERIFICATION_TOKEN.getMessage()));
		
		return userMapper.toSignUpDto(user);
	}
	
	public void markUserAsVerified(String email) {
		User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(
			USER_NOT_FOUND.getMessage()
		));
		
		user.setIsVerified(true);
		userRepository.save(user);
	}
	
	@Override
	public PaginatedResponse<GetUserDto> getUsers(
		Integer currentPage,
		Integer pageSize,
		String search
	) {
		Pageable pageable = PageRequest.of(currentPage - 1, pageSize);
		Page<User> usersPage = userRepository
			.findNonAdminUsers(search, UserRole.ADMIN.toString(), pageable);
		
		List<GetUserDto> userDtos = userMapper.toUserDtos(usersPage.getContent());
		
		return new PaginatedResponse<>(
			userDtos,
			usersPage.getTotalElements(),
			usersPage.getTotalPages()
		);
	}
	
	@Override
	public void updateUser(Long id, UpdateUserDto updateUserDto) {
		if (Objects.isNull(updateUserDto)) {
			throw new IllegalArgumentException("User can't be empty");
		}
		
		User user = userRepository
			.findByIdAndRoleNotAdminAndDeletedAtIsNull(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(
				"User not found with ID: " + id
			));
		
		userMapper.toEntity(updateUserDto, user);
		user.setEmail(updateUserDto.getEmail().toLowerCase());
		
		if (updateUserDto.getRoles() != null) {
			Set<Role> newRoles = updateUserDto.getRoles().stream()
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
