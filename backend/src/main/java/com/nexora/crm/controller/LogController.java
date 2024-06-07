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

