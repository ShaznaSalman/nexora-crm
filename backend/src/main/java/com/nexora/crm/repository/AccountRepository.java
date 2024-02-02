package com.nexora.crm.repository;

import com.nexora.crm.data.AbstractRepository;
import com.nexora.crm.data.DataStore;
import com.nexora.crm.model.Account;
import org.springframework.stereotype.Repository;

@Repository
public class AccountRepository extends AbstractRepository<Account> {
    public AccountRepository(DataStore store) {
        super(store, "accounts", Account.class);
    }
}
