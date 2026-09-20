package com.riddhi.decisionlens_ai.anomaly.service;

import com.riddhi.decisionlens_ai.anomaly.entity.Anomaly;
import com.riddhi.decisionlens_ai.anomaly.repository.AnomalyRepository;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRow;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRowRepository;
import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.repository.DatasetRepository;
import com.riddhi.decisionlens_ai.dataset.mapping.entity.ColumnMapping;
import com.riddhi.decisionlens_ai.dataset.mapping.repository.ColumnMappingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AnomalyService {

    private final AnomalyRepository anomalyRepository;
    private final DatasetRepository datasetRepository;
    private final DatasetRowRepository datasetRowRepository;
    private final ColumnMappingRepository columnMappingRepository;

    public AnomalyService(
            AnomalyRepository anomalyRepository,
            DatasetRepository datasetRepository,
            DatasetRowRepository datasetRowRepository,
            ColumnMappingRepository columnMappingRepository) {

        this.anomalyRepository = anomalyRepository;
        this.datasetRepository = datasetRepository;
        this.datasetRowRepository = datasetRowRepository;
        this.columnMappingRepository = columnMappingRepository;
    }
    @Transactional
    public List<Anomaly> detectAnomalies(Long datasetId, String columnName) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));
        anomalyRepository.deleteByDatasetIdAndColumnName(datasetId, columnName);
        List<DatasetRow> rows =
                datasetRowRepository.findByDatasetId(datasetId);

        List<ColumnMapping> mappings =
                columnMappingRepository.findByDatasetId(datasetId);

        int columnIndex = -1;

        for (ColumnMapping mapping : mappings) {
            if (mapping.getColumnName().equalsIgnoreCase(columnName)) {
                columnIndex = mapping.getColumnIndex();
                break;
            }
        }

        if (columnIndex == -1) {
            throw new RuntimeException("Column not found");
        }

        double total = 0;

        for (DatasetRow row : rows) {
            String[] values = row.getRowData().split(",");
            total += Double.parseDouble(values[columnIndex]);
        }

        double average = total / rows.size();

        List<Anomaly> anomalies = new java.util.ArrayList<>();

        for (DatasetRow row : rows) {

            String[] values = row.getRowData().split(",");
            double value = Double.parseDouble(values[columnIndex]);

            if (value > average * 2) {

                Anomaly anomaly = new Anomaly();
                anomaly.setColumnName(columnName);
                anomaly.setValue(value);
                anomaly.setIsAnomaly(true);
                anomaly.setDataset(dataset);
                anomaly.setAverageValue(average);

                anomalies.add(anomalyRepository.save(anomaly));
            }
        }

        return anomalies;
    }
    public List<Anomaly> getAnomaliesByDataset(Long datasetId) {
        return anomalyRepository.findByDatasetId(datasetId);
    }
}