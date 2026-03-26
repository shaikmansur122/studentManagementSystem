package com.mansur.studentapp.service;

import com.mansur.studentapp.model.User;
import com.mansur.studentapp.repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    // 🔹 Register user (with encryption)
    public User register(User user) {

        // Encrypt password before saving
        user.setPassword(encoder.encode(user.getPassword()));

        return repo.save(user);
    }

    // 🔹 Find user by username
    public User findByUsername(String username) {
        return repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}