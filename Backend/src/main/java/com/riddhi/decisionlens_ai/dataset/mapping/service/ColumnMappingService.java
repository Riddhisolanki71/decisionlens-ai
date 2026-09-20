package com.riddhi.decisionlens_ai.dataset.mapping.service;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.mapping.entity.ColumnMapping;
import com.riddhi.decisionlens_ai.dataset.mapping.repository.ColumnMappingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColumnMappingService {

    private final ColumnMappingRepository columnMappingRepository;

    public ColumnMappingService(
            ColumnMappingRepository columnMappingRepository
    ) {
        this.columnMappingRepository = columnMappingRepository;
    }

    public List<ColumnMapping> getMappingsByDatasetId(Long datasetId) {
        return columnMappingRepository.findByDatasetId(datasetId);
    }
    public void createMappings(Dataset dataset, String[] headers) {

        for (int i = 0; i < headers.length; i++) {

            String columnName = headers[i];

            ColumnMapping mapping = new ColumnMapping();

            mapping.setColumnName(columnName.trim());
            mapping.setMappedType(detectColumnType(columnName));
            mapping.setColumnIndex(i);
            mapping.setDataset(dataset);

            columnMappingRepository.save(mapping);
        }
    }

    private String detectColumnType(String header) {

        String column = header.toLowerCase();

        if (column.contains("price")
                || column.contains("sales")
                || column.contains("amount")
                || column.contains("quantity")
                || column.contains("count")) {

            return "NUMERIC";
        }

        if (column.contains("date") || column.contains("time")) {
            return "DATE";
        }

        return "TEXT";
    }
}