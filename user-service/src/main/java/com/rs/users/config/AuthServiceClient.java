package com.rs.users.config;

import com.rs.users.dto.AddUserRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "auth-service-client",
        url = "${auth.service.base-url}",
        configuration = FeignAuthConfig.class
)
public interface AuthServiceClient {

    @PostMapping("/api/internal/users")
    void syncUser(@RequestBody AddUserRequest request);

}
