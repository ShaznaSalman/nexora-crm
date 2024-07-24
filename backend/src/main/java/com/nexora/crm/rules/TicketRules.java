package com.nexora.crm.rules;

import com.nexora.crm.model.Ticket;
import com.nexora.crm.notify.NotificationService;
import com.nexora.crm.service.BeforeSaveEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Set;

/** A ticket that is opened as, or raised to, URGENT alerts the support team. */
@Component
public class TicketRules {
    private static final Set<String> CLOSED = Set.of("RESOLVED", "CLOSED");
    private final NotificationService notifications;

