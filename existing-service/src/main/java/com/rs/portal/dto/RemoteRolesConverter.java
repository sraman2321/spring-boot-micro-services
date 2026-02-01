package com.rs.portal.dto;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.client.RestTemplate;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record RemoteRolesConverter(RestTemplate rest)
        implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        String sub = jwt.getSubject();
        try {
            String url = "http://localhost:9001/admin/roles/" + sub;
            @SuppressWarnings("unchecked")
            var roles = rest.getForObject(url, Set.class);
            if (roles == null) return List.of();
            return ((Set<String>) roles).stream()
                    .map(r -> new SimpleGrantedAuthority("ROLE_" + r))
                    .collect(Collectors.toSet());
        } catch (Exception e) {
            return List.of();
        }
    }

}