package com.nexora.crm.service;

import com.nexora.crm.model.Deal;
import com.nexora.crm.repository.AccountRepository;
import com.nexora.crm.repository.DealRepository;
import org.springframework.stereotype.Service;

@Service
public class DealService extends AbstractCrudService<Deal> {
    private final AccountRepository accountRepository;

    public DealService(DealRepository repository, AccountRepository accountRepository) {
        super(repository);
        this.accountRepository = accountRepository;
    }

    @Override
    protected void resolveReferences(Deal e) {
        e.setAccountName(refName(accountRepository, e.getAccountId(), x -> x.getName(), "account"));
    }

    @Override
    protected void beforeSave(Deal e) {
        e.setProbability(switch (e.getStage() == null ? "" : e.getStage()) { case "PROSPECTING" -> 10; case "PROPOSAL" -> 40; case "NEGOTIATION" -> 70; case "WON" -> 100; default -> 0; });
    }
}
