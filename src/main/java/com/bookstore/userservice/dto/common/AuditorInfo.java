package com.bookstore.userservice.dto.common;

import java.util.List;

public record AuditorInfo(String email, List<String> roles) {}
