package com.bookstore.userservice.service.impl;

import com.bookstore.userservice.audit.AuditorAwareImpl;
import com.bookstore.userservice.constant.ErrorMessage;
import com.bookstore.userservice.constant.UserRole;
import com.bookstore.userservice.dto.auth.VerificationToken;
import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.role.RoleDto;
import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.entity.Role;
import com.bookstore.userservice.entity.User;
import com.bookstore.userservice.exception.NotAcceptedTermsException;
import com.bookstore.userservice.exception.UserAlreadyExistsException;
import com.bookstore.userservice.exception.UserNotFoundException;
import com.bookstore.userservice.mapper.UserMapper;
import com.bookstore.userservice.repository.RoleRepository;
import com.bookstore.userservice.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
	@Mock
	private UserRepository userRepository;
	
	@Mock
	private RoleRepository roleRepository;
	
	@Mock
	private UserMapper userMapper;
	
	@Mock
	private PasswordEncoder passwordEncoder;
	
	@Mock
	private AuditorAwareImpl auditorAwareImpl;
	
	@InjectMocks
	private UserServiceImpl userService;
	
	// TODO: ====================== createUser tests ======================
	@Test
	void createUser_shouldThrowException_whenTermsNotAccepted() {
		SignUpRequest request = new SignUpRequest();
		request.setAcceptTerms(false);
		
		NotAcceptedTermsException exception = assertThrows(
			NotAcceptedTermsException.class,
			() -> userService.createUser(request)
		);
		
		assertEquals(ErrorMessage.TERMS_NOT_ACCEPTED.getMessage(), exception.getMessage());
	}
	
	@Test
	void createUser_shouldThrowException_whenEmailAlreadyExists() {
		SignUpRequest request = new SignUpRequest();
		request.setAcceptTerms(true);
		request.setEmail("test@example.com");
		
		when(userRepository.existsByEmail(anyString())).thenReturn(true);
		
		assertThrows(UserAlreadyExistsException.class, () -> userService.createUser(request));
	}
	
	@Test
	void createUser_shouldReturnSignUpResponse_whenSuccess() {
		// Arrange
		SignUpRequest request = new SignUpRequest();
		request.setAcceptTerms(true);
		request.setEmail("test@example.com");
		request.setPassword("password");
		
		Role userRole = new Role();
		userRole.setName(UserRole.USER.toString());
		
		User user = new User();
		user.setEmail(request.getEmail());
		
		SignUpResponse response = new SignUpResponse();
		
		when(userRepository.existsByEmail(anyString())).thenReturn(false);
		when(roleRepository.findByName(UserRole.USER.toString())).thenReturn(Optional.of(userRole));
		when(userMapper.toEntity(request)).thenReturn(user);
		when(passwordEncoder.encode(anyString())).thenReturn("hashedPassword");
		when(userRepository.save(any(User.class))).thenReturn(user);
		when(userMapper.toSignUpDto(user)).thenReturn(response);
		
		// Act
		SignUpResponse result = userService.createUser(request);
		
		// Assert
		assertNotNull(result);
		verify(userRepository, times(1)).save(user);
	}
	
	// TODO: ====================== getUser tests ======================
	@Test
	void getUser_byId_shouldReturnGetUserDto_whenUserExists() {
		Long id = 1L;
		User user = new User();
		GetUserDto dto = new GetUserDto();
		
		when(userRepository.findById(id, UserRole.ADMIN.toString())).thenReturn(Optional.of(user));
		when(userMapper.toUserDto(user)).thenReturn(dto);
		
		GetUserDto result = userService.getUser(id);
		
		assertEquals(dto, result);
	}
	
	@Test
	void getUser_byId_shouldThrowException_whenUserNotFound() {
		Long id = 1L;
		when(userRepository.findById(id, UserRole.ADMIN.toString())).thenReturn(Optional.empty());
		
		assertThrows(UserNotFoundException.class, () -> userService.getUser(id));
	}
	
	@Test
	void getUser_byEmail_shouldReturnUserAuthInfo_whenUserExists() {
		String email = "test@example.com";
		User user = new User();
		UserAuthInfo authInfo = new UserAuthInfo();
		
		when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
		when(userMapper.toAuthDto(user)).thenReturn(authInfo);
		
		UserAuthInfo result = userService.getUser(email);
		
		assertEquals(authInfo, result);
	}
	
	// TODO: ====================== Verification tests ======================
	@Test
	void updateVerificationToken_shouldUpdateFields() {
		String email = "test@example.com";
		User user = new User();
		when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
		
		VerificationToken token = new VerificationToken(email, "token123", LocalDateTime.now().plusMinutes(10));
		
		userService.updateVerificationToken(token);
		
		assertEquals("token123", user.getVerificationToken());
		verify(userRepository, times(1)).save(user);
	}
	
	@Test
	void markUserAsVerified_shouldSetVerified() {
		String email = "test@example.com";
		User user = new User();
		when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
		
		userService.markUserAsVerified(email);
		
		assertTrue(user.getIsVerified());
		verify(userRepository, times(1)).save(user);
	}
	
	// TODO: ====================== Pagination tests ======================
	@Test
	void getUsers_shouldReturnPaginatedResponse() {
		User user1 = new User();
		List<User> users = List.of(user1);
		Page<User> page = new PageImpl<>(users, PageRequest.of(0, 10), 1);
		
		when(userRepository.findUsers(anyString(), anyString(), any(PageRequest.class))).thenReturn(page);
		
		UserListProjection projection = mock(UserListProjection.class);
		when(userMapper.toUserListProjection(any(User.class))).thenReturn(projection);
		
		PaginatedResponse<UserListProjection> result = userService.getUsers(1, 10, "search");
		
		assertNotNull(result);
		assertEquals(1, result.getTotalElements());
	}
	
	// TODO: ====================== Update & Delete tests ======================
	@Test
	void updateUser_shouldUpdateUserRoles() {
		Long id = 1L;
		UpdateUserDto dto = new UpdateUserDto();
		RoleDto roleDto = new RoleDto();
		roleDto.setName("USER");
		dto.setRoles(Set.of(roleDto));
		
		User user = new User();
		Role role = new Role();
		role.setName("USER");
		
		when(userRepository.findById(id, UserRole.ADMIN.toString())).thenReturn(Optional.of(user));
		when(roleRepository.findByNameIn(anySet())).thenReturn(Set.of(role));
		
		userService.updateUser(id, dto);
		
		assertFalse(user.getRoles().isEmpty());
		verify(userRepository).save(user);
	}
	
	@Test
	void deleteUser_shouldSetDeletedFields() {
		Long id = 1L;
		User user = new User();
		when(userRepository.findById(id, UserRole.ADMIN.toString())).thenReturn(Optional.of(user));
		when(auditorAwareImpl.getCurrentAuditor()).thenReturn(Optional.of("Admin"));
		
		userService.deleteUser(id);
		
		assertNotNull(user.getDeletedAt());
		assertEquals("Admin", user.getDeletedBy());
		verify(userRepository).save(user);
	}
}
