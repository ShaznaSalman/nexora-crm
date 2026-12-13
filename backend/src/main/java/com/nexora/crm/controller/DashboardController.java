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
        List<Map<String, Object>> charts = new ArrayList<>();
        charts.add(chart("Pipeline value by stage", "bars", true, dealRepository.findAll(), x -> x.getStage(), x -> x.getAmount() == null ? 0 : x.getAmount().doubleValue(), false));
        charts.add(chart("Leads by source", "donut", false, leadRepository.findAll(), x -> x.getSource(), x -> 1, false));
        charts.add(chart("Tickets by priority", "bars", false, ticketRepository.findAll(), x -> x.getPriority(), x -> 1, false));
        charts.add(chart("Campaign budget by channel", "columns", true, campaignRepository.findAll(), x -> x.getChannel(), x -> x.getBudget() == null ? 0 : x.getBudget().doubleValue(), true));
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("dataStore", dataStore.backendName());
        body.put("collections", stats);
        body.put("charts", charts);
        return body;
    }

    /** One chart: label/value pairs. Month series are in date order, everything else largest first. */
    private static <T> Map<String, Object> chart(String title, String type, boolean money, List<T> rows,
                                                 Function<T, String> label, ToDoubleFunction<T> value, boolean byLabel) {
        Map<String, Double> totals = new LinkedHashMap<>();
        rows.forEach(r -> totals.merge(Optional.ofNullable(label.apply(r)).filter(l -> !l.isBlank()).orElse("Unspecified"),
                value.applyAsDouble(r), Double::sum));
        List<Map<String, Object>> data = new ArrayList<>();
        totals.forEach((l, v) -> data.add(Map.of("label", l, "value", v)));
        data.sort(byLabel
                ? Comparator.comparing(d -> (String) d.get("label"))
                : Comparator.comparing((Map<String, Object> d) -> (Double) d.get("value")).reversed());
        Map<String, Object> c = new LinkedHashMap<>();
        c.put("title", title);
        c.put("type", type);
        c.put("money", money);
        c.put("data", data);
        return c;
    }

    private static String month(String date) {
        return date == null || date.length() < 7 ? null : date.substring(0, 7);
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
