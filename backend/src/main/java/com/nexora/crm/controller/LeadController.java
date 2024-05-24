package com.nexora.crm.controller;

import com.nexora.crm.model.Lead;
import com.nexora.crm.service.LeadService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leads")
public class LeadController extends AbstractCrudController<Lead> {
    public LeadController(LeadService service) {
        super(service);
    }
}
