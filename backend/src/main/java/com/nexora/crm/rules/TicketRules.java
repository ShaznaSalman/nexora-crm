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

    public TicketRules(NotificationService notifications) {
        this.notifications = notifications;
    }

    @EventListener
    public void beforeSave(BeforeSaveEvent<?> event) {
        if (!(event.entity() instanceof Ticket t)) return;
        Ticket prev = (Ticket) event.previous();
        boolean urgent = "URGENT".equals(t.getPriority()) && (t.getStatus() == null || !CLOSED.contains(t.getStatus()));
        boolean wasUrgent = prev != null && "URGENT".equals(prev.getPriority());
        if (urgent && !wasUrgent) {
            notifications.notifyTeam("URGENT_TICKET", "Urgent ticket: " + t.getSubject(),
                    "Account: " + (t.getAccountName() == null ? "-" : t.getAccountName())
                            + "\nAssignee: " + (t.getAssignee() == null ? "unassigned" : t.getAssignee())
                            + "\n\n" + (t.getDescription() == null ? "" : t.getDescription()));
        }
    }
}
