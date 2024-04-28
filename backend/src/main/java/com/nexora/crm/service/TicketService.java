package com.nexora.crm.service;

import com.nexora.crm.model.Ticket;
import com.nexora.crm.repository.AccountRepository;
import com.nexora.crm.repository.TicketRepository;
import org.springframework.stereotype.Service;

@Service
public class TicketService extends AbstractCrudService<Ticket> {
    private final AccountRepository accountRepository;

    public TicketService(TicketRepository repository, AccountRepository accountRepository) {
        super(repository);
        this.accountRepository = accountRepository;
    }

    @Override
    protected void resolveReferences(Ticket e) {
        e.setAccountName(refName(accountRepository, e.getAccountId(), x -> x.getName(), "account"));
    }
}
