package com.riddhi.decisionlens_ai.kpi.service;
import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.repository.DatasetRepository;
import com.riddhi.decisionlens_ai.kpi.Kpi;
import com.riddhi.decisionlens_ai.kpi.Repository.KpiRepository;
import org.springframework.stereotype.Service;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRow;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRowRepository;
import java.util.List;
import com.riddhi.decisionlens_ai.dataset.mapping.entity.ColumnMapping;
import com.riddhi.decisionlens_ai.dataset.mapping.repository.ColumnMappingRepository;

@Service
public class Kpiservice {

    private final KpiRepository kpiRepository;
    private final DatasetRepository datasetRepository;
    private final DatasetRowRepository datasetRowRepository;
    private final ColumnMappingRepository columnMappingRepository;
    public Kpiservice(
            KpiRepository kpiRepository,
            DatasetRepository datasetRepository,
            DatasetRowRepository datasetRowRepository,
            ColumnMappingRepository columnMappingRepository
    ) {
        this.kpiRepository = kpiRepository;
        this.datasetRepository = datasetRepository;
        this.datasetRowRepository = datasetRowRepository;
        this.columnMappingRepository = columnMappingRepository;
    }

    public List<Kpi> getAllKpis() {
        return kpiRepository.findAll();
    }
    public Kpi calculateRowCount(Long datasetId) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        Kpi kpi = new Kpi(
                "Row Count",
                (double) dataset.getRowCount(),
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public Kpi calculateColumnCount(Long datasetId) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        Kpi kpi = new Kpi(
                "Column Count",
                (double) dataset.getColumnCount(),
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public Kpi calculateStoredRowCount(Long datasetId) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        List<DatasetRow> rows = datasetRowRepository.findByDatasetId(datasetId);

        Kpi kpi = new Kpi(
                "Stored Row Count",
                (double) rows.size(),
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public Kpi calculateTotal(Long datasetId, String columnName) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        List<ColumnMapping> mappings =
                columnMappingRepository.findByDatasetId(datasetId);

        ColumnMapping columnMapping = mappings.stream()
                .filter(mapping -> mapping.getColumnName()
                        .equalsIgnoreCase(columnName))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Column not found"));

        List<DatasetRow> rows =
                datasetRowRepository.findByDatasetId(datasetId);

        double total = 0;

        for (DatasetRow row : rows) {

            String[] values = row.getRowData().split(",");

            int index = columnMapping.getColumnIndex();

            total += Double.parseDouble(values[index]);
        }

        Kpi kpi = new Kpi(
                "Total " + columnName,
                total,
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public Kpi calculateAverage(Long datasetId, String columnName) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        ColumnMapping columnMapping = columnMappingRepository
                .findByDatasetId(datasetId)
                .stream()
                .filter(mapping -> mapping.getColumnName()
                        .equalsIgnoreCase(columnName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Column not found"));

        List<DatasetRow> rows =
                datasetRowRepository.findByDatasetId(datasetId);

        double total = 0;

        for (DatasetRow row : rows) {
            String[] values = row.getRowData().split(",");

            int index = columnMapping.getColumnIndex();

            total += Double.parseDouble(values[index]);
        }

        double average = total / rows.size();

        Kpi kpi = new Kpi(
                "Average " + columnName,
                average,
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public Kpi calculateMax(Long datasetId, String columnName) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        List<DatasetRow> rows = datasetRowRepository.findByDatasetId(datasetId);

        double max = -Double.MAX_VALUE;

        for (DatasetRow row : rows) {

            String[] values = row.getRowData().split(",");

            List<ColumnMapping> mappings =
                    columnMappingRepository.findByDatasetId(datasetId);

            for (ColumnMapping mapping : mappings) {

                if (mapping.getColumnName().equalsIgnoreCase(columnName)) {

                    int index = mapping.getColumnIndex();

                    max = Math.max(max, Double.parseDouble(values[index]));
                }
            }
        }

        Kpi kpi = new Kpi(
                "Maximum " + columnName,
                max,
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public Kpi calculateMin(Long datasetId, String columnName) {

        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));

        List<DatasetRow> rows =
                datasetRowRepository.findByDatasetId(datasetId);

        double min = Double.MAX_VALUE;

        for (DatasetRow row : rows) {

            String[] values = row.getRowData().split(",");

            List<ColumnMapping> mappings =
                    columnMappingRepository.findByDatasetId(datasetId);

            for (ColumnMapping mapping : mappings) {

                if (mapping.getColumnName().equalsIgnoreCase(columnName)) {

                    int index = mapping.getColumnIndex();

                    min = Math.min(
                            min,
                            Double.parseDouble(values[index])
                    );
                }
            }
        }

        Kpi kpi = new Kpi(
                "Minimum " + columnName,
                min,
                dataset
        );

        return kpiRepository.save(kpi);
    }
    public List<Kpi> getKpisByDataset(Long datasetId) {
        return kpiRepository.findByDatasetId(datasetId);
    }
}