package com.riddhi.decisionlens_ai.dataset.mapping.repository;

import com.riddhi.decisionlens_ai.dataset.mapping.entity.ColumnMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ColumnMappingRepository
        extends JpaRepository<ColumnMapping, Long> {

    List<ColumnMapping> findByDatasetId(Long datasetId);

    void deleteByDatasetId(Long datasetId);
}