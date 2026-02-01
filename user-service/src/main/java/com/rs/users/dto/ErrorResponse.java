package com.rs.users.dto;

import java.time.Instant;

public record ErrorResponse(
        String code,      // USER_EMAIL_EXISTS
        String message,   // Email already registered
        int httpStatus,   // 409
        String path,
        Instant timestamp
) {
}

