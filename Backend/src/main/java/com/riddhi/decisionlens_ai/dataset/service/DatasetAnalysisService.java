package com.riddhi.decisionlens_ai.dataset.service;

import com.riddhi.decisionlens_ai.anomaly.service.AnomalyService;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRow;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRowRepository;
import com.riddhi.decisionlens_ai.dataset.mapping.entity.ColumnMapping;
import com.riddhi.decisionlens_ai.dataset.mapping.repository.ColumnMappingRepository;
import com.riddhi.decisionlens_ai.kpi.Repository.KpiRepository;
import com.riddhi.decisionlens_ai.kpi.service.Kpiservice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DatasetAnalysisService {

    private final Kpiservice kpiService;
    private final AnomalyService anomalyService;
    private final DatasetRowRepository datasetRowRepository;
    private final ColumnMappingRepository columnMappingRepository;
    private final KpiRepository kpiRepository;

    public DatasetAnalysisService(
            Kpiservice kpiService,
            AnomalyService anomalyService,
            DatasetRowRepository datasetRowRepository,
            ColumnMappingRepository columnMappingRepository,
            KpiRepository kpiRepository
    ) {
        this.kpiService = kpiService;
        this.anomalyService = anomalyService;
        this.datasetRowRepository = datasetRowRepository;
        this.columnMappingRepository = columnMappingRepository;
        this.kpiRepository = kpiRepository;
    }

    @Transactional
    public void analyzeDataset(Long datasetId) {

        // Remove old KPIs before recalculating
        kpiRepository.deleteByDatasetId(datasetId);

        List<DatasetRow> rows =
                datasetRowRepository.findByDatasetId(datasetId);

        List<ColumnMapping> mappings =
                columnMappingRepository.findByDatasetId(datasetId);

        // Basic KPIs for every dataset
        kpiService.calculateRowCount(datasetId);
        kpiService.calculateColumnCount(datasetId);
        kpiService.calculateStoredRowCount(datasetId);

        // Check every column
        for (ColumnMapping mapping : mappings) {

            String columnName = mapping.getColumnName();

            // Only calculate number-based KPIs/anomalies
            if (isNumericColumn(rows, mapping.getColumnIndex())) {

                kpiService.calculateTotal(datasetId, columnName);
                kpiService.calculateAverage(datasetId, columnName);
                kpiService.calculateMax(datasetId, columnName);
                kpiService.calculateMin(datasetId, columnName);

                anomalyService.detectAnomalies(datasetId, columnName);
            }
        }
    }

    private boolean isNumericColumn(
            List<DatasetRow> rows,
            int columnIndex
    ) {

        if (rows.isEmpty()) {
            return false;
        }

        for (DatasetRow row : rows) {

            String[] values = row.getRowData().split(",");

            if (columnIndex >= values.length) {
                return false;
            }

            try {
                Double.parseDouble(values[columnIndex].trim());
            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }
}