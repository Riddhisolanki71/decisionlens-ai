package com.riddhi.decisionlens_ai.kpi.controller;

import com.riddhi.decisionlens_ai.kpi.Kpi;
import com.riddhi.decisionlens_ai.kpi.service.Kpiservice;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@RestController
@RequestMapping("/api/kpis")
public class KpiController {

    private final Kpiservice kpiservice;

    public KpiController(Kpiservice kpiservice) {
        this.kpiservice = kpiservice;
    }
    @PostMapping("/total/{datasetId}/{columnName}")
    public Kpi calculateTotal(
            @PathVariable Long datasetId,
            @PathVariable String columnName
    ) {
        return kpiservice.calculateTotal(datasetId, columnName);
    }

    @PostMapping("/average/{datasetId}/{columnName}")
    public Kpi calculateAverage(
            @PathVariable Long datasetId,
            @PathVariable String columnName
    ) {
        return kpiservice.calculateAverage(datasetId, columnName);
    }

    @PostMapping("/max/{datasetId}/{columnName}")
    public Kpi calculateMax(
            @PathVariable Long datasetId,
            @PathVariable String columnName) {

        return kpiservice.calculateMax(datasetId, columnName);
    }

    @PostMapping("/min/{datasetId}/{columnName}")
    public Kpi calculateMin(
            @PathVariable Long datasetId,
            @PathVariable String columnName) {

        return kpiservice.calculateMin(datasetId, columnName);
    }

    @GetMapping("/{datasetId}")
    public List<Kpi> getKpisByDataset(
            @PathVariable Long datasetId) {

        return kpiservice.getKpisByDataset(datasetId);
    }

    @GetMapping
    public List<Kpi> getAllKpis() {
        return kpiservice.getAllKpis();
    }

    @PostMapping("/row-count/{datasetId}")
    public Kpi calculateRowCount(@PathVariable Long datasetId) {
        return kpiservice.calculateRowCount(datasetId);
    }

    @PostMapping("/column-count/{datasetId}")
    public Kpi calculateColumnCount(@PathVariable Long datasetId) {
        return kpiservice.calculateColumnCount(datasetId);
    }

    @PostMapping("/stored-row-count/{datasetId}")
    public Kpi calculateStoredRowCount(@PathVariable Long datasetId) {
        return kpiservice.calculateStoredRowCount(datasetId);
    }
}