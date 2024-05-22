package com.nexora.crm.controller;

import com.nexora.crm.data.DataStore;
import com.nexora.crm.repository.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DataStore dataStore;
    private final AccountRepository accountRepository;
    private final ContactRepository contactRepository;
    private final LeadRepository leadRepository;
    private final DealRepository dealRepository;
    private final ActivityRepository activityRepository;
    private final CampaignRepository campaignRepository;
    private final TicketRepository ticketRepository;

    public DashboardController(DataStore dataStore,
                               AccountRepository accountRepository,
                               ContactRepository contactRepository,
                               LeadRepository leadRepository,
                               DealRepository dealRepository,
                               ActivityRepository activityRepository,
                               CampaignRepository campaignRepository,
                               TicketRepository ticketRepository) {
        this.dataStore = dataStore;
        this.accountRepository = accountRepository;
        this.contactRepository = contactRepository;
        this.leadRepository = leadRepository;
        this.dealRepository = dealRepository;
        this.activityRepository = activityRepository;
        this.campaignRepository = campaignRepository;
        this.ticketRepository = ticketRepository;
    }

    @GetMapping
    public Map<String, Object> dashboard() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("accounts", summarize(accountRepository.findAll(), x -> x.getIndustry(), null));
        stats.put("contacts", summarize(contactRepository.findAll(), null, null));
        stats.put("leads", summarize(leadRepository.findAll(), x -> x.getStatus(), x -> x.getEstimatedValue() == null ? 0 : x.getEstimatedValue().doubleValue()));
        stats.put("deals", summarize(dealRepository.findAll(), x -> x.getStage(), x -> x.getAmount() == null ? 0 : x.getAmount().doubleValue()));
        stats.put("activities", summarize(activityRepository.findAll(), x -> x.getType(), null));
        stats.put("campaigns", summarize(campaignRepository.findAll(), x -> x.getChannel(), x -> x.getBudget() == null ? 0 : x.getBudget().doubleValue()));
        stats.put("tickets", summarize(ticketRepository.findAll(), x -> x.getStatus(), null));
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("dataStore", dataStore.backendName());
        body.put("collections", stats);
        return body;
    }

    private static <T> Map<String, Object> summarize(List<T> rows, Function<T, String> groupBy, ToDoubleFunction<T> sumBy) {
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("count", rows.size());
        if (groupBy != null) {
            Map<String, Long> groups = new TreeMap<>();
            rows.forEach(r -> groups.merge(Optional.ofNullable(groupBy.apply(r)).orElse("UNSET"), 1L, Long::sum));
            s.put("breakdown", groups);
        }
        if (sumBy != null) s.put("total", rows.stream().mapToDouble(sumBy).sum());
        return s;
    }
}
