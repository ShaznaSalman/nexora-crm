package com.nexora.crm.security;

import com.nexora.crm.audit.AuditService;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.dto.PageResponse;
import com.nexora.crm.dto.UserRequest;
import com.nexora.crm.dto.UserView;
import com.nexora.crm.exception.BadRequestException;
import com.nexora.crm.exception.ConflictException;
import com.nexora.crm.exception.ResourceNotFoundException;
import com.nexora.crm.exception.UnauthorizedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

