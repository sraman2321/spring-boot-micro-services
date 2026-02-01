package com.rs.users.controller;

import com.rs.users.dto.*;
import com.rs.users.entity.Role;
import com.rs.users.entity.UserEntity;
import com.rs.users.repository.UserRepository;
import com.rs.users.service.AdminService;
import com.rs.users.service.UserLookupService;
import com.rs.users.service.UserService;
import com.rs.users.views.UserEntityDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class AdminController {
    private final UserRepository userRepository;
    private final UserLookupService userLookupService;
    private final AdminService adminService;
    private final UserService userService;


    @GetMapping("/roles/{azureSub}")
    public ResponseEntity<?> getRoles(@PathVariable String azureSub) {
        return userRepository.findByAzureSub(azureSub)
                .map(u -> ResponseEntity
                        .ok(u.getRoles().stream().map(Role::getName)
                                .collect(Collectors.toSet())))
                .orElse(ResponseEntity.ok(Set.of()));
    }

    @GetMapping("/me")
    public ResponseEntity<?> userInfo(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaimAsString("sub");
        List<String> roles = jwt.getClaimAsStringList("roles");

        assert jwt.getIssuedAt() != null;
        assert jwt.getExpiresAt() != null;
        return ResponseEntity.ok(Map.of(
                "email", email,
                "roles", roles,
                "issuedAt", jwt.getIssuedAt(),
                "expiresAt", jwt.getExpiresAt()
        ));
    }

    @GetMapping("/profile")
    public ResponseEntity<?> profile(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaimAsString("sub");

        UserEntity user = userLookupService.loadByEmail(email);

        return ResponseEntity.ok(user);
    }

    @GetMapping("/users")
    public ResponseEntity<APIResponse<Object>> getUsers(@RequestParam(name = "search", required = false) String search,
                                                        @RequestParam(required = false, name = "createdOn")
                                                        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                                        String createdOn,
                                                        @RequestParam(required = false, name = "id")
                                                        UUID id,
                                                        @RequestParam(defaultValue = "10", name = "pageSize")
                                                        int pageSize) {
        UserCursor cursor = (createdOn != null && id != null)
                ? new UserCursor(LocalDateTime.parse(createdOn), id)
                : null;
        var users =
                adminService.users(search, cursor, pageSize);

        return ResponseEntity.ok(APIResponse.success(users));
    }

    @PostMapping("/users")
    public ResponseEntity<APIResponse<Page<UserEntityDto>>> updateUser(@RequestBody CreateUserDto dto) {


        return ResponseEntity.ok(
                APIResponse.success(adminService.createUser(dto)));
    }

    @PatchMapping("/users/{userId}")
    public ResponseEntity<APIResponse<UserEntityDto>> createUser(@PathVariable("userId") String userID,
                                                                 @RequestBody UserUpdateRequest dto) {

        return
                ResponseEntity
                        .ok(
                                APIResponse.success(adminService.updateUser(dto, userID)));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<APIResponse<UserEntityDto>> userByID(@PathVariable("userId") String id) {
        return
                ResponseEntity
                        .ok(APIResponse.success(
                                adminService.userById(id)));
    }

    @GetMapping("/roles")
    public ResponseEntity<APIResponse<List<RolesDto>>> getRoles() {

        return
                ResponseEntity
                        .ok(APIResponse.success(adminService.roles()));
    }

    @PostMapping("/roles")
    public ResponseEntity<APIResponse<List<RolesDto>>> createRoles(@RequestBody List<RolesDto> roles) {

        return
                ResponseEntity
                        .ok(APIResponse.success(adminService.roles(roles)));
    }

}
