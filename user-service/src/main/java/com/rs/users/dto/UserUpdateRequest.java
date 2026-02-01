package com.rs.users.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserUpdateRequest(String email,
                                String firstName, String lastName, Set<String> roles) {
}
