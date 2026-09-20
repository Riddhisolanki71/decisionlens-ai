package com.riddhi.decisionlens_ai.anomaly.controller;

import com.riddhi.decisionlens_ai.anomaly.entity.Anomaly;
import com.riddhi.decisionlens_ai.anomaly.service.AnomalyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/anomalies")
public class AnomalyController {

    private final AnomalyService anomalyService;

    public AnomalyController(AnomalyService anomalyService) {
        this.anomalyService = anomalyService;
    }

    @PostMapping("/{datasetId}/{columnName}")
    public List<Anomaly> detectAnomalies(
            @PathVariable Long datasetId,
            @PathVariable String columnName) {

        return anomalyService.detectAnomalies(datasetId, columnName);
    }
    @GetMapping("/{datasetId}")
    public List<Anomaly> getAnomaliesByDataset(
            @PathVariable Long datasetId) {

        return anomalyService.getAnomaliesByDataset(datasetId);
    }
}