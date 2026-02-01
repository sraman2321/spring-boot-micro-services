package com.rs.users.views;

import com.rs.users.entity.PasswordStatus;
import com.rs.users.entity.UserEntity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * DTO for {@link UserEntity}
 */
public record UserEntityDto(String id, String email, String fullName, boolean enabled, LocalDateTime createdOn,
                            PasswordStatus passwordStatus, Set<String> roles,  String lastName,
                            String firstName) implements Serializable {
}