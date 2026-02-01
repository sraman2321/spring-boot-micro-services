package com.rs.users.repository;

import com.rs.users.entity.UserEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, String> {
    Optional<UserEntity> findByAzureSub(String azureSub);

    Optional<UserEntity> findByEmail(String email);


    @Query("""
                SELECT u
                FROM UserEntity u
                WHERE
                  u.createdOn > :createdOn
                  OR (u.createdOn = :createdOn AND u.id > :id)
                ORDER BY u.createdOn ASC, u.id ASC
            """)
    List<UserEntity> findNextPage(
            @Param("createdOn") LocalDateTime createdOn,
            @Param("id") UUID id,
            Pageable pageable
    );

    @Query("""
                SELECT u
                FROM UserEntity u
                ORDER BY u.createdOn ASC, u.id ASC
            """)
    List<UserEntity> findFirstPage(Pageable pageable);

}
