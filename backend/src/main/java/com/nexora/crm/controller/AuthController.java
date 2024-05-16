package com.nexora.crm.controller;

import com.nexora.crm.dto.LoginRequest;
import com.nexora.crm.dto.PasswordChangeRequest;
import com.nexora.crm.exception.UnauthorizedException;
import com.nexora.crm.security.AuthUser;
import com.nexora.crm.security.TokenService;
import com.nexora.crm.security.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService users;
    private final TokenService tokens;

    public AuthController(UserService users, TokenService tokens) {
        this.users = users;
        this.tokens = tokens;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest req) {
        AuthUser user = users.authenticate(req.username(), req.password());
        return Map.of("token", tokens.issue(user), "user", user);
    }

