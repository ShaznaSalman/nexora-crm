package com.nexora.crm.service;

import com.nexora.crm.model.Account;

import com.nexora.crm.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService extends AbstractCrudService<Account> {

    public AccountService(AccountRepository repository) {
        super(repository);
    }
}
