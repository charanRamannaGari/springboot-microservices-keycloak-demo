package com.java.example.service.controller;

import com.java.example.service.dto.UserDto;
import com.java.example.service.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService svc;
    public UserController(UserService svc) { this.svc = svc; }

    // Public endpoint (no auth)
    @GetMapping("/public-info")
    public ResponseEntity<String> publicInfo() {
        return ResponseEntity.ok("Public info");
    }

    // Authenticated user sees their profile
    @GetMapping("/profile")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserDto> myProfile(Authentication auth) {
        // auth.getName() typically equals username
        return svc.findByUsername(auth.getName())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Admin-only endpoint
    @GetMapping
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<?> listAllUsers() {
        // return list or basic info
        return ResponseEntity.ok(svc.findAll()); // implement findAll if desired
    }
}
