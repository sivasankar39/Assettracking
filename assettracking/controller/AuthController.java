package com.example.assettracking.controller;

import com.example.assettracking.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> request) {
        return service.login(
                request.get("username"),
                request.get("password")
        );
    }

    @PostMapping("/logout")
    public String logout() {
        return service.logout();
    }
}