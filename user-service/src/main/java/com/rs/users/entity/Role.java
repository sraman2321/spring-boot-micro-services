package com.rs.users.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String description;
    private String displayName;

    @ManyToMany(mappedBy = "roles")
    private Set<UserEntity> users;

}
