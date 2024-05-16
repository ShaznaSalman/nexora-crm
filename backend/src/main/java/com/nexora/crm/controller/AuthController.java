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

