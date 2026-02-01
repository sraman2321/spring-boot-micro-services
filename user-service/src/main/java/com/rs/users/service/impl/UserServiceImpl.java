package com.rs.users.service.impl;

import com.rs.users.config.AuthServiceClient;
import com.rs.users.dto.*;
import com.rs.users.entity.PasswordStatus;
import com.rs.users.entity.Role;
import com.rs.users.entity.UserEntity;
import com.rs.users.exception.UserAlreadyExist;
import com.rs.users.exception.UserNotPresent;
import com.rs.users.repository.OtpRepository;
import com.rs.users.repository.RolesRepository;
import com.rs.users.repository.UserRepository;
import com.rs.users.service.UserService;
import com.rs.users.views.UserEntityDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;

    private final RolesRepository rolesRepository;
    private final AuthServiceClient authServiceClient;

    @Override
    public GenericResponse create(CreateUserDto dto) {
        log.info("Registering User");
        userRepository
                .findByEmail(dto.email())
                .ifPresent(userEntity -> {
                    log.info("User Already exists");
                    throw new UserAlreadyExist("User Already exists with Email:" + dto.email());
                });
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(dto.email());
        userEntity.setEnabled(true);
        userEntity.setHash(UUID.randomUUID().toString());
        userEntity.setPassword(passwordEncoder.encode(dto.password()));
        userEntity.setPasswordStatus(PasswordStatus.NEW);
        userEntity.setFullName(dto.fullName());
        userEntity.setFirstName(dto.firstName());
        userEntity.setFirstName(dto.lastName());
        userEntity.setCreatedOn(LocalDateTime.now());
        var roleFromDB = rolesRepository.findByName("ROLE_USER");
        if (roleFromDB.isPresent()) {
            userEntity.setRoles(Set.of(roleFromDB.get()));
        } else {
            Role role = new Role();
            role.setName("ROLE_USER");
            var savedRole = rolesRepository.save(role);
            userEntity.setRoles(Set.of(savedRole));
        }

        var user = userRepository.save(userEntity);
        log.info("User registered successfully");
        var syncReq = new AddUserRequest(user.getId().toString(),
                user.getEmail(), user.getPassword(), user.getRoles().stream()
                .map(Role::getName).collect(Collectors.toSet()), user.isEnabled(), AccountType.USER);
        authServiceClient.syncUser(syncReq);
        log.debug("User Synced successfully");
        return
                new GenericResponse("User has been registered successfully.");
    }

    @Override
    public UserEntityDto userByEmail(String userId) {
        AtomicReference<UserEntityDto> userDto = new AtomicReference<>();

        userRepository
                .findByEmail(userId)
                .ifPresentOrElse(userEntity -> {
                            log.debug("User details are present");
                            UserEntityDto dto = getUserEntityDto(userEntity);
                            userDto.set(dto);
                        },
                        () ->
                        {
                            log.info("User not present");
                            throw new UserNotPresent("User Not present");
                        }
                );
        return
                userDto.get();
    }

    private static @NonNull UserEntityDto getUserEntityDto(UserEntity userEntity) {
        return new UserEntityDto(
                userEntity.getId().toString(),
                userEntity.getEmail(),
                userEntity.getFullName(),
                userEntity.isEnabled(),
                userEntity.getCreatedOn(),
                userEntity.getPasswordStatus(),
                userEntity.getRoles().stream()
                        .map(Role::getName).
                        collect(Collectors.toSet()),
                userEntity.getLastName(),
                userEntity.getFirstName()
        );
    }

    @Override
    public UserEntityDto updateUserDetails(String userId, UserUpdateRequest userUpdateRequest) {
        AtomicReference<UserEntityDto> userDto = new AtomicReference<>();
        userRepository
                .findById(userId).ifPresentOrElse(user -> {
                    user.setFullName(userUpdateRequest.firstName() + " " + userUpdateRequest.lastName());
                    user.setFirstName(userUpdateRequest.firstName());
                    user.setLastName(userUpdateRequest.lastName());
                    user.setEmail(userUpdateRequest.email());
                    user.setUpdatedOn(LocalDateTime.now());
                    var roles = rolesRepository.findRolesByName(userUpdateRequest.roles());
                    user.setRoles(roles);
                    userRepository.save(user);
                    var syncReq = new AddUserRequest(user.getId().toString(),
                            user.getEmail(), user.getPassword(), user.getRoles().stream()
                            .map(Role::getName).collect(Collectors.toSet()), user.isEnabled(), AccountType.USER);
                    authServiceClient.syncUser(syncReq);
                    var dto = getUserEntityDto(user);
                    userDto.set(dto);
                    log.info("User updated successfully");
                }, () -> {
                    log.info("User not found");
                    throw new UserNotPresent("User not found");
                });
        return
                userDto.get();
    }

    @Override
    public GenericResponse resetPassword(String userId, ResetPasswordReq resetPasswordReq) {
        userRepository.findById(userId).ifPresentOrElse(user -> {
            user.setPasswordStatus(PasswordStatus.RESET);
            userRepository.save(user);
        }, () -> {
            throw new UserNotPresent("User not present");
        });
        return null;
    }

    @Override
    public GenericResponse verifyOTP(String userId, VerifyOTP verifyOTP) {
        return null;
    }

    @Override
    public GenericResponse updatePassword(String userId, SetPassword setPassword) {
        userRepository
                .findById(userId).ifPresentOrElse(user -> {
                    user.setPassword(passwordEncoder.encode(setPassword.newPassword()));
                    user.setPasswordStatus(PasswordStatus.SET);
                    var updatedPassUser = userRepository.save(user);
                    var syncReq = new AddUserRequest(user.getId().toString(),
                            updatedPassUser.getEmail(), updatedPassUser.getPassword(),
                            user.getRoles().stream()
                                    .map(Role::getName).collect(Collectors.toSet()),
                            user.isEnabled(), AccountType.USER);
                    authServiceClient.syncUser(syncReq);
                    log.info("Password updated successfully");
                }, () -> {
                    throw new UserNotPresent("User not found");
                });
        return
                new GenericResponse("Password updated successfully");

    }

    @Override
    public UserEntityDto userById(String id) {
        log.debug("Getting user by id {}", id);
        AtomicReference<UserEntityDto> userDto = new AtomicReference<>();
        userRepository.findById(id)
                .ifPresentOrElse(user -> {
                    var dto = getUserEntityDto(user);
                    userDto.set(dto);
                }, () -> {
                    log.info("User not found for given id {}", id);
                    throw new UserNotPresent("User not found");
                });
        return userDto.get();
    }

    @Override
    public Page<UserEntityDto> findAll(Pageable pageable, String search) {

        return userRepository.findAll(pageable).map(UserServiceImpl::getUserEntityDto);
    }

    @Override
    public UserPageResponse findNextPage(UserCursor cursor, String search, int pageSize) {
        Pageable pageable = PageRequest.of(0, pageSize + 1);

        List<UserEntity> users;

        if (cursor == null || cursor.createdOn() == null) {
            users = userRepository.findFirstPage(pageable);
        } else {
            Assert.notNull(cursor.createdOn(), "createdOn must not be null");
            Assert.notNull(cursor.id(), "id must not be null");
            users = userRepository.findNextPage(
                    cursor.createdOn(),
                    cursor.id(),
                    pageable
            );
        }

        boolean hasNext = users.size() > pageSize;
        if (hasNext) {
            users = users.subList(0, pageSize);
        }
        UserCursor nextCursor = null;
        if (hasNext) {
            UserEntity last = users.getLast();
            nextCursor = new UserCursor(last.getCreatedOn(), last.getId());
        }
        return new UserPageResponse(
                users.stream().map(UserServiceImpl::getUserEntityDto).toList(),
                nextCursor,
                hasNext
        );
    }
}
