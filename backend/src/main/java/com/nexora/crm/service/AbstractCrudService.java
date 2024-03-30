package com.nexora.crm.service;

import com.nexora.crm.audit.AuditService;
import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.data.Json;
import com.nexora.crm.data.Paging;
import com.nexora.crm.dto.PageResponse;
import com.nexora.crm.exception.BadRequestException;
import com.nexora.crm.exception.ResourceNotFoundException;
import com.nexora.crm.model.BaseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;

