package com.nexora.crm.service;

import com.nexora.crm.model.Campaign;

import com.nexora.crm.repository.CampaignRepository;
import org.springframework.stereotype.Service;

@Service
public class CampaignService extends AbstractCrudService<Campaign> {

    public CampaignService(CampaignRepository repository) {
        super(repository);
    }
}
