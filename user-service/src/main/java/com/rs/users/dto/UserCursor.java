package com.rs.users.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserCursor(
    LocalDateTime createdOn,
    UUID id
) {}
