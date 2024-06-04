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

    /**
     * Turns a lead into an account (reusing one with the same company name), a contact and an
     * opening deal worth the lead's estimated value, then marks the lead CONVERTED - all in one transaction.
     */
    @PostMapping("/{id}/convert")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public Map<String, String> convert(@PathVariable String id) {
        return store.inTransaction(() -> doConvert(id));
    }

    private Map<String, String> doConvert(String id) {
        Lead lead = leads.findById(id);
        if ("CONVERTED".equals(lead.getStatus())) throw new ConflictException("This lead has already been converted");
        if ("LOST".equals(lead.getStatus())) throw new ConflictException("Lost leads can't be converted; reopen it first");

        String company = lead.getCompany() == null || lead.getCompany().isBlank() ? lead.getName() : lead.getCompany().trim();
        Account account = accounts.repository().findAll().stream()
                .filter(a -> a.getName() != null && a.getName().equalsIgnoreCase(company))
                .findFirst()
                .orElseGet(() -> {
                    Account a = new Account();
                    a.setName(company);
                    return accounts.create(a);
                });

        String[] names = lead.getName().trim().split("\\s+", 2);
        Contact contact = new Contact();
        contact.setFirstName(names[0]);
        contact.setLastName(names.length > 1 ? names[1] : null);
        contact.setEmail(lead.getEmail());
        contact.setAccountId(account.getId());
        contact = contacts.create(contact);

        Deal deal = new Deal();
        deal.setTitle(company + " - new business");
        deal.setAccountId(account.getId());
        deal.setAmount(lead.getEstimatedValue());
        deal.setStage("PROSPECTING");
        deal.setCloseDate(LocalDate.now().plusDays(30).toString());
        deal = deals.create(deal);

        lead.setStatus("CONVERTED");
        leads.update(id, lead);
        audit.record("ACTION", "leads", id, "Converted to account " + account.getName() + " and deal " + deal.getTitle());
        return Map.of("accountId", account.getId(), "contactId", contact.getId(), "dealId", deal.getId(),
                "message", "Converted: account " + account.getName() + ", contact and deal created");
    }
}
