package com.riddhi.decisionlens_ai.insight.entity;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import jakarta.persistence.*;

@Entity
public class Insight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    @ManyToOne
    @JoinColumn(name = "dataset_id")
    private Dataset dataset;

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Dataset getDataset() {
        return dataset;
    }

    public void setDataset(Dataset dataset) {
        this.dataset = dataset;
    }
}