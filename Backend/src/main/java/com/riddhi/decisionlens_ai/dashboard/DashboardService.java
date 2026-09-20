package com.riddhi.decisionlens_ai.dashboard;

import com.riddhi.decisionlens_ai.anomaly.entity.Anomaly;
import com.riddhi.decisionlens_ai.anomaly.service.AnomalyService;
import com.riddhi.decisionlens_ai.dashboard.dto.AnomalyResponse;
import com.riddhi.decisionlens_ai.dashboard.dto.InsightResponse;
import com.riddhi.decisionlens_ai.dashboard.dto.KpiResponse;
import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.service.DatasetService;
import com.riddhi.decisionlens_ai.insight.entity.Insight;
import com.riddhi.decisionlens_ai.insight.service.InsightService;
import com.riddhi.decisionlens_ai.kpi.Kpi;
import com.riddhi.decisionlens_ai.kpi.service.Kpiservice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    private final DatasetService datasetService;
    private final Kpiservice kpiService;
    private final AnomalyService anomalyService;
    private final InsightService insightService;

    public DashboardService(
            DatasetService datasetService,
            Kpiservice kpiService,
            AnomalyService anomalyService,
            InsightService insightService) {

        this.datasetService = datasetService;
        this.kpiService = kpiService;
        this.anomalyService = anomalyService;
        this.insightService = insightService;
    }

    public DashboardResponse getDashboard(Long datasetId) {

        Dataset dataset = datasetService.getDatasetById(datasetId);

        List<KpiResponse> kpis = kpiService.getKpisByDataset(datasetId)
                .stream()
                .map(kpi -> new KpiResponse(
                        kpi.getId(),
                        kpi.getKpiName(),
                        kpi.getKpiValue()
                ))
                .toList();

        List<AnomalyResponse> anomalies =
                anomalyService.getAnomaliesByDataset(datasetId)
                        .stream()
                        .map(anomaly -> new AnomalyResponse(
                                anomaly.getId(),
                                anomaly.getColumnName(),
                                anomaly.getValue(),
                                anomaly.getIsAnomaly(),
                                anomaly.getAverageValue()
                        ))
                        .toList();

        List<InsightResponse> insights =
                insightService.getInsightsByDataset(datasetId)
                        .stream()
                        .map(insight -> new InsightResponse(
                                insight.getId(),
                                insight.getMessage()
                        ))
                        .toList();

        return new DashboardResponse(
                dataset,
                kpis,
                anomalies,
                insights
        );
    }
}