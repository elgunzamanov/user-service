package com.bookstore.authservice.service;

import com.bookstore.authservice.dto.UserDto;

public interface IUserService {
	UserDto getUser(Long id);
	
	void updateUser(Long id, UserDto bookDto);

	void deleteUser(Long id);
}
