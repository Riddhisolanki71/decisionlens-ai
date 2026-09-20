package com.riddhi.decisionlens_ai.insight.service;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.repository.DatasetRepository;
import com.riddhi.decisionlens_ai.insight.entity.Insight;
import com.riddhi.decisionlens_ai.insight.repository.InsightRepository;
import org.springframework.stereotype.Service;
import com.riddhi.decisionlens_ai.kpi.Kpi;
import com.riddhi.decisionlens_ai.kpi.Repository.KpiRepository;
import com.riddhi.decisionlens_ai.anomaly.entity.Anomaly;
import com.riddhi.decisionlens_ai.anomaly.repository.AnomalyRepository;
import java.util.List;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InsightService {

    private final InsightRepository insightRepository;
    private final DatasetRepository datasetRepository;
    private final KpiRepository kpiRepository;
    private final AnomalyRepository anomalyRepository;


    public InsightService(
            InsightRepository insightRepository,
            DatasetRepository datasetRepository,
            KpiRepository kpiRepository,
            AnomalyRepository anomalyRepository) {

        this.insightRepository = insightRepository;
        this.datasetRepository = datasetRepository;
        this.kpiRepository = kpiRepository;
        this.anomalyRepository = anomalyRepository;
    }
    public Insight generateDatasetSummary(Long datasetId) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        String message = "Dataset contains "
                + dataset.getRowCount()
                + " rows and "
                + dataset.getColumnCount()
                + " columns.";

        Insight insight = new Insight();
        insight.setMessage(message);
        insight.setDataset(dataset);

        return insightRepository.save(insight);
    }
    public Insight generateKpiInsight(Long datasetId, String kpiName) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        Kpi kpi = kpiRepository.findByDatasetId(datasetId)
                .stream()
                .filter(item -> item.getKpiName()
                        .equalsIgnoreCase(kpiName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("KPI not found"));

        String message;

        String formattedValue;

        if (kpi.getKpiName().toLowerCase().startsWith("average")) {
            formattedValue = String.format("%.2f", kpi.getKpiValue());
        } else {
            formattedValue = String.format("%.0f", kpi.getKpiValue());
        }

        if (kpi.getKpiName().toLowerCase().startsWith("maximum")) {

            message = "The highest " + columnName(kpi.getKpiName())
                    + " in this dataset is " + formattedValue + ".";

        } else if (kpi.getKpiName().toLowerCase().startsWith("minimum")) {

            message = "The lowest " + columnName(kpi.getKpiName())
                    + " in this dataset is " + formattedValue + ".";

        } else if (kpi.getKpiName().toLowerCase().startsWith("average")) {

            message = "The average " + columnName(kpi.getKpiName())
                    + " in this dataset is " + formattedValue + ".";

        } else if (kpi.getKpiName().toLowerCase().startsWith("total")) {

            message = "The total " + columnName(kpi.getKpiName())
                    + " in this dataset is " + formattedValue + ".";

        } else {
            message = kpi.getKpiName() + " is " + formattedValue + ".";
        }

        Insight insight = new Insight();
        insight.setMessage(message);
        insight.setDataset(dataset);

        return insightRepository.save(insight);
    }
    public Insight generateAnomalyInsight(Long datasetId) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        List<Anomaly> anomalies =
                anomalyRepository.findByDatasetId(datasetId);

        int anomalyCount = anomalies.size();

        String message;

        if (anomalyCount == 0) {

            message = "No anomalies were detected in this dataset.";

        } else {

            List<String> columns = anomalies.stream()
                    .map(Anomaly::getColumnName)
                    .distinct()
                    .toList();

            if (anomalyCount == 1) {

                message = "1 anomaly was detected in the "
                        + columns.get(0)
                        + " column.";

            } else if (columns.size() == 1) {

                message = anomalyCount
                        + " anomalies were detected in the "
                        + columns.get(0)
                        + " column.";

            } else {

                message = anomalyCount
                        + " anomalies were detected across the "
                        + String.join(" and ", columns)
                        + " columns.";
            }
        }

        Insight insight = new Insight();
        insight.setMessage(message);
        insight.setDataset(dataset);

        return insightRepository.save(insight);
    }
    private String columnName(String kpiName) {

        if (kpiName.toLowerCase().startsWith("maximum ")) {
            return kpiName.substring(8);
        } else if (kpiName.toLowerCase().startsWith("minimum ")) {
            return kpiName.substring(8);
        } else if (kpiName.toLowerCase().startsWith("average ")) {
            return kpiName.substring(8);
        } else if (kpiName.toLowerCase().startsWith("total ")) {
            return kpiName.substring(6);
        }

        return kpiName;
    }
    @Transactional
    public List<Insight> generateAllInsights(Long datasetId) {
        insightRepository.deleteByDatasetId(datasetId);
        List<Insight> insights = new ArrayList<>();

        insights.add(generateDatasetSummary(datasetId));

        List<Kpi> kpis = kpiRepository.findByDatasetId(datasetId);

        for (Kpi kpi : kpis) {
            insights.add(
                    generateKpiInsight(datasetId, kpi.getKpiName())
            );
        }

        insights.add(generateAnomalyInsight(datasetId));

        return insights;
    }
    public List<Insight> getInsightsByDataset(Long datasetId) {

        return insightRepository.findByDatasetId(datasetId);
    }
}