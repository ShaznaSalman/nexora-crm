package com.nexora.crm.controller;

import com.nexora.crm.model.Campaign;
import com.nexora.crm.service.CampaignService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController extends AbstractCrudController<Campaign> {
    public CampaignController(CampaignService service) {
        super(service);
    }
}
