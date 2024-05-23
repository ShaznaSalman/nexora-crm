package com.nexora.crm.controller;

import com.nexora.crm.model.Deal;
import com.nexora.crm.service.DealService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/deals")
public class DealController extends AbstractCrudController<Deal> {
    public DealController(DealService service) {
        super(service);
    }
}
