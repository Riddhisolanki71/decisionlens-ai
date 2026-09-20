package com.riddhi.decisionlens_ai.kpi.Repository;

import com.riddhi.decisionlens_ai.kpi.Kpi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KpiRepository extends JpaRepository<Kpi, Long> {

    List<Kpi> findByDatasetId(Long datasetId);
    void deleteByDatasetId(Long datasetId);
}