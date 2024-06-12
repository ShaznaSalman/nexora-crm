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

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private static final List<String> STAGES = List.of("PROSPECTING", "PROPOSAL", "NEGOTIATION", "WON", "LOST");
    private final DealRepository deals;

    public ReportController(DealRepository deals) {
        this.deals = deals;
    }

    /** Sales pipeline: value and probability-weighted value per stage, then every open deal. */
    @GetMapping("/pipeline.pdf")
    public ResponseEntity<byte[]> pipeline() {
        List<Deal> all = deals.findAll();
        List<String[]> byStage = new ArrayList<>();
        double openValue = 0, weighted = 0;
        for (String stage : STAGES) {
            List<Deal> in = all.stream().filter(d -> stage.equals(d.getStage())).toList();
            double value = in.stream().mapToDouble(d -> nz(d.getAmount())).sum();
            double w = in.stream().mapToDouble(d -> nz(d.getAmount()) * (d.getProbability() == null ? 0 : d.getProbability()) / 100.0).sum();
            if (!stage.equals("WON") && !stage.equals("LOST")) {
                openValue += value;
                weighted += w;
            }
            byStage.add(new String[]{stage, String.valueOf(in.size()), PdfBuilder.money(value), PdfBuilder.money(w)});
        }
        List<String[]> open = all.stream()
                .filter(d -> d.getStage() != null && !Set.of("WON", "LOST").contains(d.getStage()))
                .sorted(Comparator.comparing(Deal::getCloseDate, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(d -> new String[]{d.getTitle(), d.getAccountName(), d.getStage(), PdfBuilder.money(d.getAmount()), d.getCloseDate()})
                .toList();

        Map<String, String> summary = new LinkedHashMap<>();
        summary.put("Generated", LocalDate.now().toString());
        summary.put("Open deals", String.valueOf(open.size()));
        summary.put("Open pipeline value", PdfBuilder.money(openValue));
        summary.put("Weighted forecast", PdfBuilder.money(weighted));

        byte[] pdf = new PdfBuilder("Sales pipeline report", "Deals by stage, weighted by stage probability")
                .keyValues(summary)
                .heading("By stage")
                .table(new String[]{"Stage", "Deals", "Value", "Weighted"}, byStage, new float[]{3, 1, 2, 2}, 1, 2, 3)
                .heading("Open deals")
                .table(new String[]{"Deal", "Account", "Stage", "Amount", "Close date"}, open, new float[]{4, 3, 2, 2, 2}, 3)
                .build();
        return PdfBuilder.response(pdf, "pipeline-report.pdf");
    }

    private static double nz(Double d) {
        return d == null ? 0 : d;
    }
}
