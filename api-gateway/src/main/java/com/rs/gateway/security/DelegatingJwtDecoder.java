package com.rs.gateway.security;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import reactor.core.publisher.Mono;

import java.util.Base64;

public class DelegatingJwtDecoder implements ReactiveJwtDecoder {

    private final ReactiveJwtDecoder azureDecoder;

    public DelegatingJwtDecoder(ReactiveJwtDecoder azureDecoder) {
        this.azureDecoder = azureDecoder;
    }

    @Override
    public Mono<Jwt> decode(String token) throws JwtException {
        String iss = extractIssuer(token);
        if (iss == null) return azureDecoder.decode(token); // fallback
        return azureDecoder.decode(token);

    }

    private String extractIssuer(String token) {
        try {
            String[] parts = token.split("\\.");
            String payload = new String(Base64.getUrlDecoder().decode(parts[1]));
            // very light parsing (not production): find "iss":"..."
            int idx = payload.indexOf("\"iss\"");
            if (idx == -1) return null;
            int start = payload.indexOf("\"", idx + 5) + 1;
            int end = payload.indexOf("\"", start);
            return payload.substring(start, end);
        } catch ( Exception e ) {
            return null;
        }
    }
}
