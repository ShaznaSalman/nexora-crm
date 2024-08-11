package com.nexora.crm;

import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Deal;
import com.nexora.crm.model.Lead;
import com.nexora.crm.model.Ticket;
import com.nexora.crm.repository.ContactRepository;
import com.nexora.crm.service.TicketService;
import com.nexora.crm.repository.DealRepository;
import com.nexora.crm.service.DealService;
import com.nexora.crm.service.LeadService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {"spring.profiles.active=dev", "app.firebase.credentials=", "app.files.local-dir=target/test-uploads"})
@AutoConfigureMockMvc
class CrmWorkflowTest {
    @Autowired
    MockMvc mvc;
    @Autowired
    LeadService leads;
    @Autowired
    DealService dealService;
    @Autowired
    DealRepository deals;
    @Autowired
    ContactRepository contacts;
    @Autowired
    TicketService tickets;
    @Autowired
    DataStore store;

    @Test
    void urgentTicketsAlertTheTeam() {
        Ticket t = new Ticket();
        t.setSubject("Checkout down " + System.nanoTime());
        t.setAccountId("acc-bright");
        t.setPriority("URGENT");
        t.setStatus("OPEN");
        tickets.create(t);
        assertThat(store.findAll("notifications").stream()
                .anyMatch(n -> "URGENT_TICKET".equals(n.get("type")) && String.valueOf(n.get("subject")).contains(t.getSubject()))).isTrue();
    }

    private Lead newLead(String company) {
        Lead l = new Lead();
        l.setName("Nadeesha Perera");
        l.setCompany(company);
        l.setEmail("nadeesha@example.com");
        l.setStatus("QUALIFIED");
        l.setEstimatedValue(18000.0);
        return leads.create(l);
    }

    @Test
    void dealProbabilityFollowsTheStage() {
        Deal d = new Deal();
        d.setTitle("Test deal");
        d.setStage("NEGOTIATION");
        assertThat(dealService.create(d).getProbability()).isEqualTo(70);
    }

