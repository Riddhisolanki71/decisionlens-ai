package com.riddhi.decisionlens_ai.insight.repository;

import com.riddhi.decisionlens_ai.insight.entity.Insight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InsightRepository extends JpaRepository<Insight, Long> {
    List<Insight> findByDatasetId(Long datasetId);
    void deleteByDatasetId(Long datasetId);
}