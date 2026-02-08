package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.user.*;

public interface IUserService {
	RegisterResponseDto createUser(RegisterRequestDto registerRequestDto);
	
	GetUserDto getUser(Long id);
	
	PaginatedResponse<GetUserDto> getUsers(Integer currentPage, Integer pageSize, String search);
	
	AuthUserDto getUser(String email);
	
	void updateUser(Long id, UpdateUserDto updateUserDto);

	void deleteUser(Long id);
}
