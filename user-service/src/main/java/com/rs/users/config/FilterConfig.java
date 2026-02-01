package com.rs.users.config;

import com.rs.users.filter.GatewayAuthFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<GatewayAuthFilter> gatewayFilter() {
        FilterRegistrationBean<GatewayAuthFilter> bean =
                new FilterRegistrationBean<>();

        bean.setFilter(new GatewayAuthFilter());
        bean.setOrder(1); // very early
        return bean;
    }
}
