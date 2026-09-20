package com.riddhi.decisionlens_ai.dataset.repository;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DatasetRepository extends JpaRepository<Dataset, Long> {

}