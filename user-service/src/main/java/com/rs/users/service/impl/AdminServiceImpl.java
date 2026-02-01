package com.rs.users.service.impl;

import com.rs.users.dto.*;
import com.rs.users.entity.Role;
import com.rs.users.repository.RolesRepository;
import com.rs.users.service.AdminService;
import com.rs.users.service.UserService;
import com.rs.users.views.UserEntityDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;


@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Slf4j
public class AdminServiceImpl implements AdminService {

    private final UserService userService;
    private final RolesRepository rolesRepository;

    @Override
    public Page<UserEntityDto> users(String search, Pageable pageable) {

        return userService.findAll(pageable, search);

    }

    @Override
    public UserPageResponse users(String search, UserCursor cursor, int pageSize) {


        return userService.findNextPage(cursor, search, pageSize);
    }

    @Override
    public UserEntityDto userById(String id) {
        return userService.userById(id);
    }

    @Override
    public List<RolesDto> roles() {
        return
                rolesRepository.findAll().stream().map(role ->
                                new RolesDto(role.getId(), role.getName(),
                                        StringUtils.hasText(
                                                role.getDisplayName()) ? role.getDisplayName() :
                                                role.getName()
                                                        .replace("ROLE_", ""),
                                        role.getDescription()
                                )

                        )
                        .toList();
    }

    @Override
    public List<RolesDto> roles(List<RolesDto> roles) {
        log.info("Updating roles");
        var updatedRoles = roles.stream()
                .map(role -> {


                    var dbRoleO = rolesRepository.findByName(role.name());
                    if (dbRoleO.isPresent()) {
                        var dbRole = dbRoleO.get();
                        dbRole.setDisplayName(role.displayName());
                        dbRole.setDescription(role.description());
                        return dbRole;
                    } else {
                        var newRole = new Role();
                        newRole.setName(role.name());
                        newRole.setDisplayName(role.displayName());
                        newRole.setDescription(role.description());
                        return newRole;
                    }

                })
                .toList();
        rolesRepository.saveAll(updatedRoles);
        log.info("Updated roles updated");
        return roles();
    }

    @Override
    public Page<UserEntityDto> createUser(CreateUserDto dto) {
        var userCreated = userService.create(dto);
        log.info("User created successfully:{} ", userCreated);
        Pageable pageable = PageRequest.of(0, 10);
        return userService.findAll(pageable, "");

    }


    @Override
    public UserEntityDto updateUser(UserUpdateRequest dto, String userID) {
        return userService.updateUserDetails(userID, dto);
    }

}
