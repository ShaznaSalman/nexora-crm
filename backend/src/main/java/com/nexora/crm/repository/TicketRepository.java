package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Ticket;
import org.springframework.stereotype.Repository;

@Repository
public class TicketRepository extends AbstractRepository<Ticket> {
    public TicketRepository(DataStore store) {
        super(store, "tickets", Ticket.class);
    }
}
