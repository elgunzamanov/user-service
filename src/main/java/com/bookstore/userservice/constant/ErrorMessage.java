package com.bookstore.userservice.constant;

import lombok.Getter;

@Getter
public enum ErrorMessage {
	INVALID_CREDENTIALS("Invalid username or password"),
	TERMS_NOT_ACCEPTED("User must accept terms and conditions."),
	EMAIL_ALREADY_SIGNED_UP("This email is already signed up."),
	DEFAULT_ROLE_NOT_FOUND("Default role not found."),
	USER_NOT_FOUND("User not found."),
	ROLE_NOT_FOUND("Role not found."),
	INVALID_VERIFICATION_TOKEN("Invalid  verification token"),
	USER_ALREADY_VERIFIED("User already verified.");
	
	private final String message;
	
	ErrorMessage(String message) {
		this.message = message;
	}
}
