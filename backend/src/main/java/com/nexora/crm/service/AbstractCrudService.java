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

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;

/**
 * Create, update and delete each run in one transaction together with the business rules they
 * trigger (BeforeSaveEvent listeners) and the audit-log entry, so they succeed or fail together.
 */
public abstract class AbstractCrudService<T extends BaseEntity> {
    protected final AbstractRepository<T> repository;
    private ApplicationEventPublisher events;
    private AuditService audit;
    private Set<String> fields;

    protected AbstractCrudService(AbstractRepository<T> repository) {
        this.repository = repository;
    }

    @Autowired
    public void setEvents(ApplicationEventPublisher events) {
        this.events = events;
    }

    @Autowired
    public void setAudit(AuditService audit) {
        this.audit = audit;
    }

    public AbstractRepository<T> repository() {
        return repository;
    }

