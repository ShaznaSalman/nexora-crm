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

    @Test
    @WithMockUser(roles = "MANAGER")
    void convertingALeadCreatesAccountContactAndDealOnce() throws Exception {
        String company = "Convert Co " + System.nanoTime();
        Lead lead = newLead(company);
        long contactsBefore = contacts.count();

        mvc.perform(post("/api/leads/" + lead.getId() + "/convert"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dealId").exists());

        assertThat(leads.findById(lead.getId()).getStatus()).isEqualTo("CONVERTED");
        assertThat(contacts.count()).isEqualTo(contactsBefore + 1);
        Deal deal = deals.findAll().stream().filter(d -> (company + " - new business").equals(d.getTitle())).findFirst().orElseThrow();
        assertThat(deal.getAmount()).isEqualTo(18000.0);
        assertThat(deal.getAccountName()).isEqualTo(company);
        assertThat(deal.getProbability()).isEqualTo(10);

        mvc.perform(post("/api/leads/" + lead.getId() + "/convert")).andExpect(status().isConflict());
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    void conversionReusesAnExistingAccount() throws Exception {
        Lead lead = newLead("HelixSoft");
        mvc.perform(post("/api/leads/" + lead.getId() + "/convert"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value("acc-helix"));
    }

    @Test
    @WithMockUser(roles = "STAFF")
    void staffCannotConvertLeads() throws Exception {
        Lead lead = newLead("Staff Co");
        mvc.perform(post("/api/leads/" + lead.getId() + "/convert")).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "STAFF")
    void pipelineReportIsAPdf() throws Exception {
        byte[] pdf = mvc.perform(get("/api/reports/pipeline.pdf"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsByteArray();
        assertThat(new String(pdf, 0, 4)).isEqualTo("%PDF");
    }
}
