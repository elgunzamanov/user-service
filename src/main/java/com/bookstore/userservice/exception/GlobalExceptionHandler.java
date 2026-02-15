package com.bookstore.userservice.exception;

import com.bookstore.userservice.dto.common.ErrorResponse;
import lombok.NonNull;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
		MethodArgumentNotValidException ex,
		@NonNull HttpHeaders headers,
		@NonNull HttpStatusCode status,
		@NonNull WebRequest request
	) {
		List<String> errorMessages = ex.getBindingResult()
			.getAllErrors()
			.stream()
			.map(ObjectError::getDefaultMessage)
			.toList();
		
		String combinedMessage = String.join("<br/>", errorMessages);
		
		ErrorResponse errorResponse = new ErrorResponse(
			request.getDescription(false),
			HttpStatus.BAD_REQUEST.value(),
			combinedMessage,
			LocalDateTime.now()
		);
		
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleUserAlreadyExistsException(UserAlreadyExistsException ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler({UserNotFoundException.class, RoleNotFoundException.class})
	public ResponseEntity<ErrorResponse> handleNotFoundExceptions(Exception ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.NOT_FOUND, request);
	}
	
	@ExceptionHandler(NotAcceptedTermsException.class)
	public ResponseEntity<ErrorResponse> handleNotAcceptedTermsException(NotAcceptedTermsException ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler(InvalidVerificationToken.class)
	public ResponseEntity<ErrorResponse> handleInvalidVerificationToken(InvalidVerificationToken ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler(UserAlreadyVerifiedException.class)
	public ResponseEntity<ErrorResponse> handleUserAlreadyVerifiedException(UserAlreadyVerifiedException ex, WebRequest request) {
		return buildErrorResponse(ex, HttpStatus.CONFLICT, request);
	}
	
	private ResponseEntity<ErrorResponse> buildErrorResponse(Exception ex, HttpStatus status, WebRequest request) {
		ErrorResponse errorResponse = new ErrorResponse(
			request.getDescription(false),
			status.value(),
			ex.getMessage(),
			LocalDateTime.now()
		);
		return new ResponseEntity<>(errorResponse, status);
	}
}
