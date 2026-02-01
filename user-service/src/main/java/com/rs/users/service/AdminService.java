package com.rs.users.service;

import com.rs.users.dto.*;
import com.rs.users.views.UserEntityDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AdminService {
    Page<UserEntityDto> users(String search, Pageable pageable);

    UserPageResponse users(String search, UserCursor cursor, int pageSize);

    UserEntityDto userById(String id);

    List<RolesDto> roles();

    List<RolesDto> roles(List<RolesDto> roles);

    Page<UserEntityDto> createUser(CreateUserDto dto);

    UserEntityDto updateUser(UserUpdateRequest dto, String userID);
}
