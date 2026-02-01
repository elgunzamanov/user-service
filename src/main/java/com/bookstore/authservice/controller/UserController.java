package com.bookstore.authservice.controller;

import com.bookstore.authservice.constant.UserStatus;
import com.bookstore.authservice.dto.UserDto;
import com.bookstore.authservice.dto.common.ResponseDto;
import com.bookstore.authservice.service.IUserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class UserController {
	private final IUserService iUserService;
	
	@GetMapping("/users/{id}")
	public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
		UserDto userDto = iUserService.getUser(id);
		
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(userDto);
	}
	
	@PutMapping("/users/{id}")
	public ResponseEntity<ResponseDto> updateUser(
		@PathVariable Long id,
		@Valid @RequestBody UserDto userDto
	) {
		iUserService.updateUser(id, userDto);
		
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(new ResponseDto(UserStatus.UPDATED.getCode(), UserStatus.UPDATED.getMessage()));
	}
	
	@DeleteMapping("/users/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		iUserService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}
}
