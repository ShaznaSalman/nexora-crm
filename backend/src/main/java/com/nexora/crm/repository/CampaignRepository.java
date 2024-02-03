package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Campaign;
import org.springframework.stereotype.Repository;

@Repository
public class CampaignRepository extends AbstractRepository<Campaign> {
    public CampaignRepository(DataStore store) {
        super(store, "campaigns", Campaign.class);
    }
}
