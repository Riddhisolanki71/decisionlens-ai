package com.riddhi.decisionlens_ai.dashboard.dto;

public class KpiResponse {

    private Long id;
    private String kpiName;
    private Double kpiValue;

    public KpiResponse(Long id, String kpiName, Double kpiValue) {
        this.id = id;
        this.kpiName = kpiName;
        this.kpiValue = kpiValue;
    }

    public Long getId() {
        return id;
    }

    public String getKpiName() {
        return kpiName;
    }

    public Double getKpiValue() {
        return kpiValue;
    }
}