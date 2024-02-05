package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Deal;
import org.springframework.stereotype.Repository;

@Repository
public class DealRepository extends AbstractRepository<Deal> {
    public DealRepository(DataStore store) {
        super(store, "deals", Deal.class);
    }
}
