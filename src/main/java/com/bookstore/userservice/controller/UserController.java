package com.bookstore.userservice.controller;

import com.bookstore.userservice.constant.UserStatus;
import com.bookstore.userservice.dto.auth.VerificationToken;
import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.dto.common.ErrorResponse;
import com.bookstore.userservice.dto.common.SuccessResponse;
import com.bookstore.userservice.service.UserService;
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
@RequestMapping(path = "/users", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class UserController {
	private final UserService userService;
	
	@Operation(
		summary = "Create User REST API for Sign Up",
		description = "REST API to create new User inside Book Store"
	)
	@ApiResponses({
		@ApiResponse(
			responseCode = "201",
			description = "HTTP Status CREATED"
		),
		@ApiResponse(
			responseCode = "500",
			description = "HTTP Status Internal Server Error",
			content = @Content(
				schema = @Schema(implementation = ErrorResponse.class)
			)
		)
	})
	@PostMapping
	public SignUpResponse createUser(@RequestBody SignUpRequest signUpRequest) {
		return userService.createUser(signUpRequest);
	}
	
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
				schema = @Schema(implementation = ErrorResponse.class)
			)
		)
	})
	@GetMapping("/{id}")
	public ResponseEntity<SuccessResponse<GetUserDto>> getUser(@PathVariable Long id) {
		GetUserDto getUserDto = userService.getUser(id);
		
		SuccessResponse<GetUserDto> successResponse = SuccessResponse.<GetUserDto>builder()
			.status(HttpStatus.OK.value())
			.data(getUserDto)
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
	}
	
	@GetMapping
	public UserAuthInfo getUser(@RequestParam String email) {
		return userService.getUser(email);
	}
	
	@PutMapping("/verification-token")
	public void updateVerificationToken(@RequestBody VerificationToken verificationToken) {
		userService.updateVerificationToken(verificationToken);
	}
	
	@GetMapping("/verification-token")
	public SignUpResponse getUserByVerificationToken(@RequestParam String verificationToken) {
		return userService.getUserByVerificationToken(verificationToken);
	}
	
	@PutMapping
	public void markUserAsVerified(@RequestParam String email) {
		userService.markUserAsVerified(email);
	}
	
	@Operation(
		summary = "Get User Details Paginated REST API",
		description = "REST API to get User details paginated"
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
				schema = @Schema(implementation = ErrorResponse.class)
			)
		)
	})
	@GetMapping("/page/{currentPage}")
	public ResponseEntity<SuccessResponse<PaginatedResponse<UserListProjection>>> getUsers(
		@PathVariable Integer currentPage,
		@RequestParam Integer pageSize,
		@RequestParam(required = false) String search
	) {
		PaginatedResponse<UserListProjection> paginatedResponse = userService
			.getUsers(currentPage, pageSize, search);
		
		SuccessResponse<PaginatedResponse<UserListProjection>> successResponse = SuccessResponse
			.<PaginatedResponse<UserListProjection>>builder()
			.status(HttpStatus.OK.value())
			.data(paginatedResponse)
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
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
				schema = @Schema(implementation = ErrorResponse.class)
			)
		)
	})
	@PutMapping("/{id}")
	public ResponseEntity<SuccessResponse<Void>> updateUser(
		@PathVariable Long id,
		@Valid @RequestBody UpdateUserDto updateUserDto
	) {
		userService.updateUser(id, updateUserDto);
		
		SuccessResponse<Void> successResponse = SuccessResponse.<Void>builder()
			.status(HttpStatus.OK.value())
			.message(UserStatus.UPDATED.getMessage())
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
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
				schema = @Schema(implementation = ErrorResponse.class)
			)
		)
	})
	@DeleteMapping("/{id}")
	public ResponseEntity<SuccessResponse<Void>> deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		
		SuccessResponse<Void> successResponse = SuccessResponse.<Void>builder()
			.status(HttpStatus.OK.value())
			.message(UserStatus.DELETED.getMessage())
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
	}
}
