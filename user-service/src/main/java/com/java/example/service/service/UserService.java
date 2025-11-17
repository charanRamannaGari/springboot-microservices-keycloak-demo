package com.java.example.service.service;

import com.java.example.service.dto.UserDto;
import com.java.example.service.entity.User;
import com.java.example.service.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public Optional<UserDto> findByUsername(String username) {
        return repo.findByUsername(username).map(u -> new UserDto(u.getId(), u.getUsername(), u.getFullName(), u.getEmail()));
    }

    public Optional<UserDto> findAll() {
        return Optional.of(new UserDto(1L, "charan", "ramanna", "charan@gmail.com"));
    }
}
