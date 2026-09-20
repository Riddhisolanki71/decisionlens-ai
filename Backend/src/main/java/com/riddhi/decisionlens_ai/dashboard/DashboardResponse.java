package com.riddhi.decisionlens_ai.dashboard;

import com.riddhi.decisionlens_ai.dashboard.dto.AnomalyResponse;
import com.riddhi.decisionlens_ai.dashboard.dto.InsightResponse;
import com.riddhi.decisionlens_ai.dashboard.dto.KpiResponse;
import com.riddhi.decisionlens_ai.dataset.entity.Dataset;

import java.util.List;

public class DashboardResponse {

    private Dataset dataset;
    private List<KpiResponse> kpis;
    private List<AnomalyResponse> anomalies;
    private List<InsightResponse> insights;

    public DashboardResponse(
            Dataset dataset,
            List<KpiResponse> kpis,
            List<AnomalyResponse> anomalies,
            List<InsightResponse> insights) {

        this.dataset = dataset;
        this.kpis = kpis;
        this.anomalies = anomalies;
        this.insights = insights;
    }

    public Dataset getDataset() {
        return dataset;
    }

    public List<KpiResponse> getKpis() {
        return kpis;
    }

    public List<AnomalyResponse> getAnomalies() {
        return anomalies;
    }

    public List<InsightResponse> getInsights() {
        return insights;
    }
}