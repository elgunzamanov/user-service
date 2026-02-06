package com.bookstore.userservice.controller;

import com.bookstore.userservice.constant.UserStatus;
import com.bookstore.userservice.dto.AuthUserDto;
import com.bookstore.userservice.dto.UserDto;
import com.bookstore.userservice.dto.common.ErrorResponseDto;
import com.bookstore.userservice.dto.common.ResponseDto;
import com.bookstore.userservice.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
	name = "REST APIs for Users in Book Store",
	description = "REST APIs in Book Store to GET, UPDATE AND DELETE user details"
)
@RestController
@RequestMapping(path = "/api/v1", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class UserController {
	private final IUserService iUserService;
	
	@Operation(
		summary = "Get User Details REST API",
		description = "REST API to get User details based on ID"
	)
	@ApiResponses({
		@ApiResponse(
			responseCode = "200",
			description = "HTTP Status OK"
		),
		@ApiResponse(
			responseCode = "500",
			description = "HTTP Status Internal Server Error",
			content = @Content(
				schema = @Schema(implementation = ErrorResponseDto.class)
			)
		)
	})
	@GetMapping("/users/{id}")
	public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
		UserDto userDto = iUserService.getUser(id);
		
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(userDto);
	}
	
	@GetMapping("/users")
	public ResponseEntity<AuthUserDto> getUser(@RequestParam String email) {
		AuthUserDto authUserDto = iUserService.getUser(email);
		
		return ResponseEntity
			.status(HttpStatus.OK)
			.body(authUserDto);
	}
	
	@Operation(
		summary = "Update User Details REST API",
		description = "REST API to update User details based on ID"
	)
	@ApiResponses({
		@ApiResponse(
			responseCode = "200",
			description = "HTTP Status OK"
		),
		@ApiResponse(
			responseCode = "500",
			description = "HTTP Status Internal Server Error",
			content = @Content(
				schema = @Schema(implementation = ErrorResponseDto.class)
			)
		)
	})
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
	
	@Operation(
		summary = "Delete User REST API",
		description = "REST API to delete User based on ID"
	)
	@ApiResponses({
		@ApiResponse(
			responseCode = "200",
			description = "HTTP Status OK"
		),
		@ApiResponse(
			responseCode = "500",
			description = "HTTP Status Internal Server Error",
			content = @Content(
				schema = @Schema(implementation = ErrorResponseDto.class)
			)
		)
	})
	@DeleteMapping("/users/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		iUserService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}
}
