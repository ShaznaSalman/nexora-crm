package com.nexora.crm.controller;

import com.nexora.crm.model.Contact;
import com.nexora.crm.service.ContactService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contacts")
public class ContactController extends AbstractCrudController<Contact> {
    public ContactController(ContactService service) {
        super(service);
    }
}
