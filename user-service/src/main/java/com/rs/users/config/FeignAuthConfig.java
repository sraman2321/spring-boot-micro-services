package com.rs.users.config;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignAuthConfig {

    @Bean
    public RequestInterceptor oauth2Interceptor(ServiceTokenProvider provider) {
        return request -> {
            String token = provider.getToken();
            request.header("Authorization", "Bearer " + token);
        };
    }
}
