package com.nexora.crm.controller;

import com.nexora.crm.dto.PageResponse;
import com.nexora.crm.dto.UserRequest;
import com.nexora.crm.dto.UserView;
import com.nexora.crm.security.AuthUser;
import com.nexora.crm.security.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

/** User administration. Restricted to ADMIN in SecurityConfig. */
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService users;

    public UserController(UserService users) {
        this.users = users;
    }

    @GetMapping
    public PageResponse<UserView> list(@RequestParam(required = false) String q,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "20") int size) {
        return users.list(q, page, size);
    }

