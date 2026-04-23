package com.example.jwt_auth_system.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.example.jwt_auth_system.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}