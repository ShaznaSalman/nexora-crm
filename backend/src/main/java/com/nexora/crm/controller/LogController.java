package com.nexora.crm.controller;

import com.nexora.crm.audit.AuditService;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.data.Paging;
import com.nexora.crm.dto.PageResponse;
import com.nexora.crm.notify.NotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Read-only views of the audit log (admins and managers) and sent alerts (admins). Newest first. */
@RestController
public class LogController {
    private final DataStore store;

    public LogController(DataStore store) {
        this.store = store;
    }

    @GetMapping("/api/audit-log")
    public PageResponse<Map<String, Object>> auditLog(@RequestParam(required = false) String q,
                                                      @RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "20") int size) {
        return pageOf(AuditService.COLLECTION, q, page, size);
    }

