package com.nexora.crm.controller;

import com.nexora.crm.data.DataStore;
import com.nexora.crm.repository.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DataStore dataStore;
    private final AccountRepository accountRepository;
    private final ContactRepository contactRepository;
    private final LeadRepository leadRepository;
    private final DealRepository dealRepository;
    private final ActivityRepository activityRepository;
    private final CampaignRepository campaignRepository;
    private final TicketRepository ticketRepository;

