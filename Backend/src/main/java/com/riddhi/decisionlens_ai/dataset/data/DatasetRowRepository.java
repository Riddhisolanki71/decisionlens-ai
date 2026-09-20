package com.riddhi.decisionlens_ai.dataset.data;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DatasetRowRepository extends JpaRepository<DatasetRow, Long> {

    List<DatasetRow> findByDatasetId(Long datasetId);

    void deleteByDatasetId(Long datasetId);

}