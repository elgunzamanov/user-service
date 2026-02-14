package com.bookstore.userservice.service.impl;

import com.bookstore.userservice.constant.UserRole;
import com.bookstore.userservice.dto.auth.VerificationToken;
import com.bookstore.userservice.dto.common.AuditorInfo;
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
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.bookstore.userservice.constant.ErrorMessage.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final UserMapper userMapper;
	private final AuditorAware<AuditorInfo> auditorAware;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	@Transactional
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
		User user = userRepository.findById(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		return userMapper.toUserDto(user);
	}
	
	@Override
	public UserAuthInfo getUser(String email) {
		User user = userRepository.findByEmail(email)
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		return userMapper.toAuthDto(user);
	}
	
	@Override
	@Transactional
	public void updateVerificationToken(VerificationToken verificationToken) {
		User user = userRepository
			.findByEmail(verificationToken.email())
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		user.setVerificationToken(verificationToken.token());
		user.setVerificationTokenExpiresAt(verificationToken.expiresAt());
		userRepository.save(user);
	}
	
	@Override
	public SignUpResponse getUserByVerificationToken(String verificationToken) {
		User user = userRepository.findByVerificationToken(verificationToken)
			.orElseThrow(() -> new InvalidVerificationToken(INVALID_VERIFICATION_TOKEN.getMessage()));
		
		return userMapper.toSignUpDto(user);
	}
	
	@Override
	@Transactional
	public void markUserAsVerified(String email) {
		User user = userRepository.findByEmail(email)
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		user.setIsVerified(true);
		userRepository.save(user);
	}
	
	@Override
	public PaginatedResponse<UserListProjection> getUsers(
		Integer currentPage,
		Integer pageSize,
		String search
	) {
		Pageable pageable = PageRequest.of(currentPage - 1, pageSize);
		
		Page<User> usersPage = userRepository.findUsers(search, UserRole.ADMIN.toString(), pageable);
		
		List<UserListProjection> dtoList = usersPage
			.stream()
			.map(userMapper::toUserListProjection)
			.toList();
		
		return new PaginatedResponse<>(
			dtoList,
			usersPage.getTotalElements(),
			usersPage.getTotalPages()
		);
	}
	
	@Override
	@Transactional
	public void updateUser(Long id, UpdateUserDto updateUserDto) {
		User user = userRepository
			.findById(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		userMapper.toEntity(updateUserDto, user);
		
		Set<String> roleNames = updateUserDto.getRoles()
			.stream()
			.map(r -> r.getName().toUpperCase())
			.collect(Collectors.toSet());
		
		Set<Role> roles = roleRepository.findByNameIn(roleNames);
		
		if (roles.size() != roleNames.size()) {
			throw new RoleNotFoundException(ROLE_NOT_FOUND.getMessage());
		}
		
		userRepository.save(user);
	}
	
	@Override
	@Transactional
	public void deleteUser(Long id) {
		User user = userRepository
			.findById(id, UserRole.ADMIN.toString())
			.orElseThrow(() -> new UserNotFoundException(USER_NOT_FOUND.getMessage()));
		
		user.setDeletedAt(LocalDateTime.now());
		user.setDeletedBy(getCurrentAuditor().email());
		
		userRepository.save(user);
	}
	
	private AuditorInfo getCurrentAuditor() {
		return auditorAware.getCurrentAuditor()
			.orElse(new AuditorInfo("Anonymous", List.of()));
	}
}
