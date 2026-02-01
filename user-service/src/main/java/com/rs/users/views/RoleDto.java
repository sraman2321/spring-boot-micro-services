package com.rs.users.views;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.rs.users.entity.Role}
 */
@Value
public class RoleDto implements Serializable {
    String name;
}