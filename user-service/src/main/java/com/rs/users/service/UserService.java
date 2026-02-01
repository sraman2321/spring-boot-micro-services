package com.rs.users.service;

import com.rs.users.dto.*;
import com.rs.users.views.UserEntityDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

public interface UserService {
    @Transactional
    GenericResponse create(CreateUserDto dto);

    UserEntityDto userByEmail(String userId);


    UserEntityDto updateUserDetails(String userId, UserUpdateRequest userUpdateRequest);


    GenericResponse resetPassword(String userId, ResetPasswordReq resetPasswordReq);

    GenericResponse verifyOTP(String userId, VerifyOTP verifyOTP);

    GenericResponse updatePassword(String userId, SetPassword setPassword);

    UserEntityDto userById(String id);

    Page<UserEntityDto> findAll(Pageable pageable, String search);

    UserPageResponse findNextPage(UserCursor cursor, String search, int pageSize);
}
