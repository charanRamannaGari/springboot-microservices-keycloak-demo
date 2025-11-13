package com.java.example.service.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/profile")
    @PreAuthorize("hasRole('user') or hasRole('admin')")
    public Map<String, String> me() {
        return Map.of("user", "demo-user", "message", "This is a protected user info endpoint");
    }
}
