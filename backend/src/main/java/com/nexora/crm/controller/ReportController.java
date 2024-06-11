package com.nexora.crm.controller;

import com.nexora.crm.model.Deal;
import com.nexora.crm.report.PdfBuilder;
import com.nexora.crm.repository.DealRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.*;

