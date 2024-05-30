package com.nexora.crm.controller;

import com.nexora.crm.audit.AuditService;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.exception.ConflictException;
import com.nexora.crm.model.Account;
import com.nexora.crm.model.Contact;
import com.nexora.crm.model.Deal;
import com.nexora.crm.model.Lead;
import com.nexora.crm.service.AccountService;
import com.nexora.crm.service.ContactService;
import com.nexora.crm.service.DealService;
import com.nexora.crm.service.LeadService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/leads")
public class LeadConversionController {
    private final LeadService leads;
    private final AccountService accounts;
    private final ContactService contacts;
    private final DealService deals;
    private final DataStore store;
    private final AuditService audit;

    public LeadConversionController(LeadService leads, AccountService accounts, ContactService contacts, DealService deals,
                                    DataStore store, AuditService audit) {
        this.leads = leads;
        this.accounts = accounts;
        this.contacts = contacts;
        this.deals = deals;
        this.store = store;
        this.audit = audit;
    }

