package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Lead;
import org.springframework.stereotype.Repository;

@Repository
public class LeadRepository extends AbstractRepository<Lead> {
    public LeadRepository(DataStore store) {
        super(store, "leads", Lead.class);
    }
}
