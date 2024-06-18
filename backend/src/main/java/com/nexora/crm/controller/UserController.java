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

