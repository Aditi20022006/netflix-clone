package com.aditi.demo.controller;

import com.aditi.demo.dto.LoginRequest;
import com.aditi.demo.dto.RegisterRequest;
import com.aditi.demo.entity.User;
import com.aditi.demo.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
