package com.nexora.crm.controller;

import com.nexora.crm.model.Ticket;
import com.nexora.crm.service.TicketService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
public class TicketController extends AbstractCrudController<Ticket> {
    public TicketController(TicketService service) {
        super(service);
    }
}
