package com.rs.users.config;

import com.rs.users.dto.TokenResponse;
import lombok.Synchronized;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;

@Component
public class ServiceTokenProvider {

    private final RestTemplate restTemplate;
    private String cachedToken;
    private Instant expiresAt;

    public ServiceTokenProvider(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Synchronized
    public String getToken() {

        if (cachedToken != null && Instant.now().isBefore(expiresAt)) {
            return cachedToken;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("user-service", "user-service-secret");
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<String> request = new HttpEntity<>(
                "grant_type=client_credentials&scope=auth.user.read auth.user.write",
                headers
        );

        ResponseEntity<TokenResponse> response =
                restTemplate.postForEntity(
                        "http://localhost:9000/oauth2/token",
                        request,
                        TokenResponse.class
                );

        if (response.getStatusCode() == HttpStatusCode.valueOf(200) && response.getBody() != null) {
            var body = response.getBody();
            cachedToken = body.accessToken();
            expiresAt = Instant.now()
                    .plusSeconds(body.expiresIn() - 30);
            return cachedToken;
        } else {
            throw new RuntimeException();

        }
    }

}

