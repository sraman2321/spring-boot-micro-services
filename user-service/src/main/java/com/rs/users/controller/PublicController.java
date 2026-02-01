package com.rs.users.controller;

import com.rs.users.dto.APIResponse;
import com.rs.users.dto.CreateUserDto;
import com.rs.users.dto.GenericResponse;
import com.rs.users.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class PublicController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<APIResponse<GenericResponse>> createUser(@RequestBody CreateUserDto dto) {

        return ResponseEntity.ok(
                APIResponse.success(userService.create(dto)));
    }

}
