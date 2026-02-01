package com.rs.users.dto;

public record CreateUserDto(
        String email,
        String fullName, String password, String firstName, String lastName) {

}