package com.example.jwt_auth_system.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.jwt_auth_system.service.AuthService;
import com.example.jwt_auth_system.util.JwtUtil;
import com.example.jwt_auth_system.model.User;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public User signup(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) {

        User existing = service.login(user.getUsername());

        if (existing != null &&
                passwordEncoder.matches(user.getPassword(), existing.getPassword())) {

            String accessToken = jwtUtil.generateToken(user.getUsername());
            String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

            return Map.of(
                    "accessToken", accessToken,
                    "refreshToken", refreshToken
            );
        }

        throw new RuntimeException("Invalid credentials");
    }
    @PostMapping("/refresh")
    public String refresh(@RequestParam String refreshToken) {

        String username = jwtUtil.extractUsername(refreshToken);

        if (jwtUtil.validateToken(refreshToken, username)) {
            return jwtUtil.generateToken(username);
        }

        throw new RuntimeException("Invalid refresh token");
    }
}