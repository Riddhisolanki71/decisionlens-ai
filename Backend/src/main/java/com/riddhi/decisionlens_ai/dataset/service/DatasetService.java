package com.riddhi.decisionlens_ai.dataset.service;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.repository.DatasetRepository;
import org.springframework.stereotype.Service;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.web.multipart.MultipartFile;
import com.riddhi.decisionlens_ai.dataset.dto.DatasetUploadResponse;
import java.time.LocalDateTime;

import java.io.InputStreamReader;
import java.io.IOException;

import java.util.List;

import com.riddhi.decisionlens_ai.dataset.mapping.service.ColumnMappingService;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRow;
import com.riddhi.decisionlens_ai.dataset.data.DatasetRowRepository;
import com.riddhi.decisionlens_ai.dataset.mapping.repository.ColumnMappingRepository;
import com.riddhi.decisionlens_ai.kpi.Repository.KpiRepository;
import com.riddhi.decisionlens_ai.anomaly.repository.AnomalyRepository;
import com.riddhi.decisionlens_ai.insight.repository.InsightRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;

@Service
public class DatasetService {

    private final DatasetAnalysisService datasetAnalysisService;
    private final DatasetRowRepository datasetRowRepository;
    private final DatasetRepository datasetRepository;
    private final ColumnMappingService columnMappingService;
    private final ColumnMappingRepository columnMappingRepository;
    private final KpiRepository kpiRepository;
    private final AnomalyRepository anomalyRepository;
    private final InsightRepository insightRepository;

    public DatasetService(
            DatasetRepository datasetRepository,
            ColumnMappingService columnMappingService,
            DatasetRowRepository datasetRowRepository,
            DatasetAnalysisService datasetAnalysisService,
            ColumnMappingRepository columnMappingRepository,
            KpiRepository kpiRepository,
            AnomalyRepository anomalyRepository,
            InsightRepository insightRepository
    ) {
        this.datasetRepository = datasetRepository;
        this.columnMappingService = columnMappingService;
        this.datasetRowRepository = datasetRowRepository;
        this.datasetAnalysisService = datasetAnalysisService;
        this.columnMappingRepository = columnMappingRepository;
        this.kpiRepository = kpiRepository;
        this.anomalyRepository = anomalyRepository;
        this.insightRepository = insightRepository;
    }

    public List<Dataset> getAllDatasets() {
        return datasetRepository.findAll();
    }

    public DatasetUploadResponse uploadDataset(MultipartFile file)
            throws IOException, CsvValidationException {

        // Check if a file was uploaded
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please upload a CSV file.");
        }

        String fileName = file.getOriginalFilename();

        // Check file type
        if (fileName == null || !fileName.toLowerCase().endsWith(".csv")) {
            throw new IllegalArgumentException("Only CSV files are supported.");
        }

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(file.getInputStream()))) {

            // Read header
            String[] header = reader.readNext();

            // Check if CSV is empty
            if (header == null) {
                throw new IllegalArgumentException("CSV file is empty.");
            }

            int rowCount = 0;

            String[] row;
            List<String[]> rows = new ArrayList<>();

            // Read and validate every data row
            while ((row = reader.readNext()) != null) {

                // Check number of values
                if (row.length != header.length) {
                    throw new IllegalArgumentException(
                            "Invalid CSV: row " + (rowCount + 2)
                                    + " has " + row.length
                                    + " values, but " + header.length
                                    + " were expected."
                    );
                }

                // Check for empty values
                for (String value : row) {
                    if (value == null || value.trim().isEmpty()) {
                        throw new IllegalArgumentException(
                                "Invalid CSV: row " + (rowCount + 2)
                                        + " contains an empty value."
                        );
                    }
                }

                // Check numeric columns
                // Column 0 is assumed to be a text column.
                // All remaining columns must contain numbers.
                for (int i = 1; i < row.length; i++) {
                    try {
                        Double.parseDouble(row[i].trim());
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException(
                                "Invalid CSV: row " + (rowCount + 2)
                                        + ", column '" + header[i]
                                        + "' must contain a numeric value."
                        );
                    }
                }

                rowCount++;
                rows.add(row);
            }

            // Check that CSV contains at least one data row
            if (rows.isEmpty()) {
                throw new IllegalArgumentException(
                        "CSV must contain at least one data row."
                );
            }

            int columnCount = header.length;

            // Create dataset
            Dataset dataset = new Dataset();
            dataset.setFileName(file.getOriginalFilename());
            dataset.setRowCount(rowCount);
            dataset.setColumnCount(columnCount);
            dataset.setUploadedAt(LocalDateTime.now());

            // Save dataset
            Dataset savedDataset = datasetRepository.save(dataset);

            // Save dataset rows
            for (String[] csvRow : rows) {

                String rowData = String.join(",", csvRow);

                DatasetRow datasetRow = new DatasetRow(
                        savedDataset,
                        rowData
                );

                datasetRowRepository.save(datasetRow);
            }

            // Create column mappings
            columnMappingService.createMappings(savedDataset, header);

            // Analyze dataset
            datasetAnalysisService.analyzeDataset(savedDataset.getId());

            // Return upload response
            return new DatasetUploadResponse(
                    savedDataset.getId(),
                    savedDataset.getFileName(),
                    savedDataset.getRowCount(),
                    savedDataset.getColumnCount(),
                    savedDataset.getUploadedAt()
            );
        }
    }

    public Dataset getDatasetById(Long datasetId) {
        return datasetRepository.findById(datasetId)
                .orElseThrow(() -> new RuntimeException("Dataset not found"));
    }

    /**
     * Deletes a dataset and every record that depends on it.
     * <p>
     * The entities here only have a @ManyToOne back to Dataset (no
     * @OneToMany/cascade configured on Dataset itself), so JPA will not
     * cascade this delete automatically. Each child table is cleared
     * explicitly instead, in an order that never leaves an orphaned
     * foreign key, all inside one transaction so a failure partway
     * through rolls back everything rather than leaving the dataset
     * half-deleted.
     */
    @Transactional
    public void deleteDataset(Long datasetId) {

        // Confirms the dataset exists; throws the same "Dataset not found"
        // RuntimeException (-> HTTP 404) used everywhere else if it doesn't.
        Dataset dataset = getDatasetById(datasetId);

        datasetRowRepository.deleteByDatasetId(datasetId);
        columnMappingRepository.deleteByDatasetId(datasetId);
        kpiRepository.deleteByDatasetId(datasetId);
        anomalyRepository.deleteByDatasetId(datasetId);
        insightRepository.deleteByDatasetId(datasetId);

        datasetRepository.delete(dataset);
    }
}