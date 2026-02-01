package com.rs.users.constants;

public enum ErrorCode {

    USER_EMAIL_EXISTS("Email already registered"),
    USER_NOT_FOUND("User not found"),
    INVALID_PASSWORD("Invalid password"),
    OTP_EXPIRED("OTP expired"),
    AUTH_401("Unauthorized"),
    AUTH_403("Access denied"),
    SERVER_500("Internal server error");

    private final String defaultMessage;

    ErrorCode(String defaultMessage) {
        this.defaultMessage = defaultMessage;
    }

    public String message() {
        return defaultMessage;
    }
}
