package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.auth.VerificationTokenRequest;
import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.user.*;

public interface UserService {
	SignUpResponse createUser(SignUpRequest signUpRequest);
	
	GetUserDto getUser(Long id);
	
	PaginatedResponse<GetUserDto> getUsers(Integer currentPage, Integer pageSize, String search);
	
	UserAuthInfo getUser(String email);
	
	void updateVerificationToken(VerificationTokenRequest verificationTokenRequest);
	
	SignUpResponse getUserByVerificationToken(String verificationToken);
	
	void markUserAsVerified(String email);
	
	void updateUser(Long id, UpdateUserDto updateUserDto);

	void deleteUser(Long id);
}
