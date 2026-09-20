package com.riddhi.decisionlens_ai.insight.controller;

import com.riddhi.decisionlens_ai.insight.entity.Insight;
import com.riddhi.decisionlens_ai.insight.service.InsightService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/insights")
public class InsightController {

    private final InsightService insightService;

    public InsightController(InsightService insightService) {
        this.insightService = insightService;
    }

    @PostMapping("/summary/{datasetId}")
    public Insight generateDatasetSummary(
            @PathVariable Long datasetId) {

        return insightService.generateDatasetSummary(datasetId);
    }

    @GetMapping("/{datasetId}")
    public List<Insight> getInsightsByDataset(
            @PathVariable Long datasetId) {

        return insightService.getInsightsByDataset(datasetId);
    }

    @PostMapping("/generate/{datasetId}")
    public List<Insight> generateAllInsights(
            @PathVariable Long datasetId) {

        return insightService.generateAllInsights(datasetId);
    }

    @PostMapping("/anomaly/{datasetId}")
    public Insight generateAnomalyInsight(
            @PathVariable Long datasetId) {

        return insightService.generateAnomalyInsight(datasetId);
    }

    @PostMapping("/kpi/{datasetId}/{kpiName}")
    public Insight generateKpiInsight(
            @PathVariable Long datasetId,
            @PathVariable String kpiName) {

        return insightService.generateKpiInsight(datasetId, kpiName);
    }
}