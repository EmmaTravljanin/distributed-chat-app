package com.chatapp.authservice.controller;

import com.chatapp.authservice.dto.LoginRequest;
import com.chatapp.authservice.service.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return jwtService.generateToken(
                request.getUsername()
        );
    }
}