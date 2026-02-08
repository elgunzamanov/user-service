package com.bookstore.userservice.controller;

import com.bookstore.userservice.constant.UserStatus;
import com.bookstore.userservice.dto.common.PaginatedResponse;
import com.bookstore.userservice.dto.user.*;
import com.bookstore.userservice.dto.common.ErrorResponse;
import com.bookstore.userservice.dto.common.SuccessResponse;
import com.bookstore.userservice.service.IUserService;
import com.bookstore.userservice.service.impl.UserServiceImpl;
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
	private final UserServiceImpl userServiceImpl;
	
	@Operation(
		summary = "Create User REST API",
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
	@PostMapping("/users")
	public ResponseEntity<SuccessResponse<RegisterResponseDto>> createUser(
		@Valid @RequestBody RegisterRequestDto registerRequestDto
	) {
		RegisterResponseDto registerResponseDto = iUserService.createUser(registerRequestDto);
		
		SuccessResponse<RegisterResponseDto> successResponse = SuccessResponse.<RegisterResponseDto>builder()
			.status(HttpStatus.CREATED.value())
			.message(UserStatus.CREATED.getMessage())
			.data(registerResponseDto)
			.build();
		
		return ResponseEntity.status(HttpStatus.CREATED).body(successResponse);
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
	@GetMapping("/users/{id}")
	public ResponseEntity<SuccessResponse<GetUserDto>> getUser(@PathVariable Long id) {
		GetUserDto getUserDto = iUserService.getUser(id);
		
		SuccessResponse<GetUserDto> successResponse = SuccessResponse.<GetUserDto>builder()
			.status(HttpStatus.OK.value())
			.data(getUserDto)
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
	}
	
	@GetMapping("/users")
	public ResponseEntity<SuccessResponse<AuthUserDto>> getUser(@RequestParam String email) {
		AuthUserDto authUserDto = iUserService.getUser(email);
		
		SuccessResponse<AuthUserDto> successResponse = SuccessResponse.<AuthUserDto>builder()
			.status(HttpStatus.OK.value())
			.data(authUserDto)
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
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
	@GetMapping("/users/page/{currentPage}")
	public ResponseEntity<SuccessResponse<PaginatedResponse<GetUserDto>>> getUsers(
		@PathVariable Integer currentPage,
		@RequestParam Integer pageSize,
		@RequestParam(required = false) String search
	) {
		PaginatedResponse<GetUserDto> paginatedResponse = userServiceImpl
			.getUsers(currentPage, pageSize, search);
		
		SuccessResponse<PaginatedResponse<GetUserDto>> successResponse = SuccessResponse.<PaginatedResponse<GetUserDto>>builder()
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
	@PutMapping("/users/{id}")
	public ResponseEntity<SuccessResponse<Void>> updateUser(
		@PathVariable Long id,
		@Valid @RequestBody UpdateUserDto updateUserDto
	) {
		iUserService.updateUser(id, updateUserDto);
		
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
	@DeleteMapping("/users/{id}")
	public ResponseEntity<SuccessResponse<Void>> deleteUser(@PathVariable Long id) {
		iUserService.deleteUser(id);
		
		SuccessResponse<Void> successResponse = SuccessResponse.<Void>builder()
			.status(HttpStatus.NO_CONTENT.value())
			.message(UserStatus.DELETED.getMessage())
			.build();
		
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(successResponse);
	}
}
