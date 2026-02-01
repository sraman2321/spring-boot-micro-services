package com.rs.users.controller;

import com.rs.users.dto.*;
import com.rs.users.service.UserService;
import com.rs.users.views.UserEntityDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class UserController {

    private final UserService userService;

    @GetMapping("/details")
    public ResponseEntity<APIResponse<UserEntityDto>> userByEmail(@RequestParam("email") String userId) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                userService.userByEmail(userId)));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<APIResponse<UserEntityDto>> userByID(@PathVariable("userId") String id) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                userService.userById(id)));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<APIResponse<UserEntityDto>> updateUserDetails(@PathVariable("userId") String id,
                                                                        @RequestBody UserUpdateRequest userUpdateRequest) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                userService.updateUserDetails(id, userUpdateRequest)));
    }

    @PatchMapping("/{userId}/password-reset")
    public ResponseEntity<APIResponse<GenericResponse>> updatePassword(@PathVariable("userId") String id,
                                                                       @RequestBody ResetPasswordReq resetPasswordReq) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                userService.resetPassword(id, resetPasswordReq)));
    }

    @PatchMapping("{userId}/password-reset/verify-otp")
    public ResponseEntity<APIResponse<GenericResponse>> verifyOtp(@PathVariable("userId") String id,
                                                                  @RequestBody VerifyOTP verifyOTP) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                userService.verifyOTP(id, verifyOTP)));
    }

    @PatchMapping("{userId}/password")
    public ResponseEntity<APIResponse<GenericResponse>> updatePassword(@PathVariable("userId") String id,
                                                                       @RequestBody SetPassword setPassword) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                userService
                                        .updatePassword(id, setPassword)));
    }
}
