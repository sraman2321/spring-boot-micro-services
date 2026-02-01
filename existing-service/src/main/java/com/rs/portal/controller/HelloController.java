package com.rs.portal.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/api/hello")
    public String hello() { return "hello world"; }

    @GetMapping("/api/adminOnly")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() { return "admin content"; }
}
