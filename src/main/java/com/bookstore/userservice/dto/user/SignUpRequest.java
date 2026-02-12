package com.bookstore.userservice.dto.user;

import lombok.Data;

@Data
public final class SignUpRequest {
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	private Boolean acceptTerms;
}
