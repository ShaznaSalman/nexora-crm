package com.nexora.crm.service;

import com.nexora.crm.model.Activity;
import com.nexora.crm.repository.AccountRepository;
import com.nexora.crm.repository.ActivityRepository;
import org.springframework.stereotype.Service;

@Service
public class ActivityService extends AbstractCrudService<Activity> {
    private final AccountRepository accountRepository;

    public ActivityService(ActivityRepository repository, AccountRepository accountRepository) {
        super(repository);
        this.accountRepository = accountRepository;
    }

    @Override
    protected void resolveReferences(Activity e) {
        e.setAccountName(refName(accountRepository, e.getAccountId(), x -> x.getName(), "account"));
    }
}
