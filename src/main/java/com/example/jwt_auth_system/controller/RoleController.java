package com.example.jwt_auth_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleController {

    @GetMapping("/user/data")
    public String userData() {
        return "User content";
    }

    @GetMapping("/admin/data")
    public String adminData() {
        return "Admin content";
    }
}
