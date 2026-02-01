package com.rs.users.repository;

import com.rs.users.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RolesRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String roleUser);

    @Query("""
            select r from Role r
            where r.name in(:roles)
            """)
    Set<Role> findRolesByName(@Param("roles") Set<String> roles);
}
