package com.rs.users.exception;

public class UserNotPresent extends RuntimeException {
    public UserNotPresent(String message) {
        super(message);
    }
}
