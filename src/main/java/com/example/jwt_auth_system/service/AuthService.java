package com.example.jwt_auth_system.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.jwt_auth_system.repository.UserRepository;
import com.example.jwt_auth_system.model.User;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // 🔥 encrypt
        return repo.save(user);
    }

    public User login(String username) {
        return repo.findByUsername(username).orElse(null);
    }


}