package com.nexora.crm.service;

import com.nexora.crm.model.Lead;

import com.nexora.crm.repository.LeadRepository;
import org.springframework.stereotype.Service;

@Service
public class LeadService extends AbstractCrudService<Lead> {

    public LeadService(LeadRepository repository) {
        super(repository);
    }
}
