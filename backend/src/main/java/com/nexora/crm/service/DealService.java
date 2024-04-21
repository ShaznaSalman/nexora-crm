package com.nexora.crm.service;

import com.nexora.crm.model.Deal;
import com.nexora.crm.repository.AccountRepository;
import com.nexora.crm.repository.DealRepository;
import org.springframework.stereotype.Service;

@Service
public class DealService extends AbstractCrudService<Deal> {
    private final AccountRepository accountRepository;

