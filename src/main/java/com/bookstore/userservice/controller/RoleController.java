package com.bookstore.userservice.controller;

import com.bookstore.userservice.dto.common.ErrorResponse;
import com.bookstore.userservice.dto.common.SuccessResponse;
import com.bookstore.userservice.dto.role.GetRoleDto;
import com.bookstore.userservice.service.IRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
	name = "REST APIs for User Roles in Book Store",
	description = "REST APIs in Book Store to GET all roles"
)
@RestController
@RequestMapping(path = "/users/roles", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class RoleController {
	private final IRoleService iRoleService;
	
	@Operation(
		summary = "Get User Roles REST API",
		description = "REST API to get User roles"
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
	@GetMapping
	public ResponseEntity<SuccessResponse<List<GetRoleDto>>> getAllRoles() {
		List<GetRoleDto> allRolesDto = iRoleService.getAllRoles();
		
		SuccessResponse<List<GetRoleDto>> successResponse = SuccessResponse.<List<GetRoleDto>>builder()
			.status(HttpStatus.OK.value())
			.data(allRolesDto)
			.build();
		
		return ResponseEntity.status(HttpStatus.OK).body(successResponse);
	}
}
