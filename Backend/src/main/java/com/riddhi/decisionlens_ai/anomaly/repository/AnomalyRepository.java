package com.riddhi.decisionlens_ai.anomaly.repository;

import com.riddhi.decisionlens_ai.anomaly.entity.Anomaly;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnomalyRepository extends JpaRepository<Anomaly, Long> {

    List<Anomaly> findByDatasetId(Long datasetId);

    void deleteByDatasetIdAndColumnName(Long datasetId, String columnName);

    void deleteByDatasetId(Long datasetId);
}