package com.rs.users.dto;

import java.util.Set;

public record AddUserRequest(String userId, String username,
                             String passwordHash, Set<String> roles, boolean active, AccountType type) {
}