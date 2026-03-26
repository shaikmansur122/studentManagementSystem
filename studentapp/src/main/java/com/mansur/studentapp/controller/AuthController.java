package com.mansur.studentapp.controller;

import com.mansur.studentapp.model.User;
import com.mansur.studentapp.security.JwtUtil;
import com.mansur.studentapp.service.UserService;

import jakarta.validation.Valid;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserService userService;
    private final BCryptPasswordEncoder encoder;

    public AuthController(JwtUtil jwtUtil,
                          UserService userService,
                          BCryptPasswordEncoder encoder) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
        this.encoder = encoder;
    }

    // 🔹 REGISTER API
    @PostMapping("/register")
    public String register(@Valid @RequestBody User user) {

        userService.register(user);

        return "User registered successfully";
    }

    // 🔹 LOGIN API
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> req) {

        String username = req.get("username");
        String password = req.get("password");

        // Fetch user from DB
        User user = userService.findByUsername(username);

        // 🔥 Compare encrypted password
        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Generate JWT
        String token = jwtUtil.generateToken(username);

        return Map.of("token", token);
    }
}