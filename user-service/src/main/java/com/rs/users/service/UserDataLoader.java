package com.rs.users.service;

import com.rs.users.entity.PasswordStatus;
import com.rs.users.entity.Role;
import com.rs.users.entity.UserEntity;
import com.rs.users.repository.RolesRepository;
import com.rs.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserDataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RolesRepository roleRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (userRepository.count() > 10) return;

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        List<UserEntity> users = new ArrayList<>(200_000);

        for (int i = 1; i <= 200_000; i++) {
            UserEntity user = new UserEntity();
            user.setAzureSub(UUID.randomUUID().toString());
            user.setEmail("user" + i + "@example.com");
            user.setFirstName("First" + i);
            user.setLastName("Last" + i);
            user.setFullName("First" + i + " Last" + i);
            user.setEnabled(true);
            user.setPassword("password"); // or encoded
            user.setPasswordStatus(PasswordStatus.NEW);
            user.setHash(UUID.randomUUID().toString());
            user.setCreatedOn(LocalDateTime.now());
            user.setUpdatedOn(LocalDateTime.now());
            user.setRoles(Set.of(userRole));
            user.setUserId(UUID.randomUUID().toString());

            users.add(user);

            // Batch insert every 1000 records
            if (i % 1000 == 0) {
                userRepository.saveAll(users);
                users.clear();
            }
        }
    }
}
