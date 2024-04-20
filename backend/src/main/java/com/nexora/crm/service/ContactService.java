package com.nexora.crm.service;

import com.nexora.crm.model.Contact;
import com.nexora.crm.repository.AccountRepository;
import com.nexora.crm.repository.ContactRepository;
import org.springframework.stereotype.Service;

@Service
public class ContactService extends AbstractCrudService<Contact> {
    private final AccountRepository accountRepository;

    public ContactService(ContactRepository repository, AccountRepository accountRepository) {
        super(repository);
        this.accountRepository = accountRepository;
    }

    @Override
    protected void resolveReferences(Contact e) {
        e.setAccountName(refName(accountRepository, e.getAccountId(), x -> x.getName(), "account"));
    }
}
