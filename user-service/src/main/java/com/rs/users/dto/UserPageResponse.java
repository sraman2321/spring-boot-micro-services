package com.rs.users.dto;

import com.rs.users.views.UserEntityDto;

import java.util.List;

public record UserPageResponse(
        List<UserEntityDto> data,
        UserCursor nextCursor,
        boolean hasNext
) {
}
