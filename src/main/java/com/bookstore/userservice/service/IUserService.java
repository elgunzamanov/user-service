package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.AuthUserDto;
import com.bookstore.userservice.dto.RegisterRequestDto;
import com.bookstore.userservice.dto.RegisterResponseDto;
import com.bookstore.userservice.dto.UserDto;

public interface IUserService {
	RegisterResponseDto createUser(RegisterRequestDto registerRequestDto);
	
	UserDto getUser(Long id);
	
	AuthUserDto getUser(String email);
	
	void updateUser(Long id, UserDto bookDto);

	void deleteUser(Long id);
}
