package com.nexora.crm.controller;

import com.nexora.crm.model.Activity;
import com.nexora.crm.service.ActivityService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activities")
public class ActivityController extends AbstractCrudController<Activity> {
    public ActivityController(ActivityService service) {
        super(service);
    }
}
