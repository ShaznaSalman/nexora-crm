package com.nexora.crm.controller;

import com.nexora.crm.model.Account;
import com.nexora.crm.service.AccountService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController extends AbstractCrudController<Account> {
    public AccountController(AccountService service) {
        super(service);
    }
}
