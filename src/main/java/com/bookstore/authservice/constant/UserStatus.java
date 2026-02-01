package com.bookstore.authservice.constant;

import lombok.Getter;

@Getter
public enum UserStatus {
    CREATED("201", "User created successfully."),
    UPDATED("200", "User updated successfully.");

    private final String code;
    private final String message;

    UserStatus(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
