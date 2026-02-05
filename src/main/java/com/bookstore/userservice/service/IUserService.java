package com.bookstore.userservice.service;

import com.bookstore.userservice.dto.AuthUserDto;
import com.bookstore.userservice.dto.UserDto;

public interface IUserService {
	UserDto getUser(Long id);
	
	AuthUserDto getUser(String email);
	
	void updateUser(Long id, UserDto bookDto);

	void deleteUser(Long id);
}
