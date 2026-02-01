package com.bookstore.authservice.exception;

import com.bookstore.authservice.dto.common.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDto> handleGlobalException(Exception ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDto> handleUserAlreadyExistsException(UserAlreadyExistsException ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler({UserNotFoundException.class, RoleNotFoundException.class})
	public ResponseEntity<ErrorResponseDto> handleNotFoundExceptions(Exception ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.NOT_FOUND, request);
	}
	
	private ResponseEntity<ErrorResponseDto> buildErrorResponse(Exception ex, HttpStatus status, WebRequest request) {
		ErrorResponseDto errorResponse = new ErrorResponseDto(
			request.getDescription(false),
			status,
			ex.getMessage(),
			LocalDateTime.now()
		);
		return new ResponseEntity<>(errorResponse, status);
	}
}
