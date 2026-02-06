package com.bookstore.userservice.constant;

import lombok.Getter;

@Getter
public enum ErrorMessage {
	INVALID_CREDENTIALS("Invalid username or password");
	
	private final String message;
	
	ErrorMessage(String message) {
		this.message = message;
	}
}
