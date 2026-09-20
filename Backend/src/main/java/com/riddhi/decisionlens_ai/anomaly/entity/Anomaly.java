package com.riddhi.decisionlens_ai.anomaly.entity;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import jakarta.persistence.*;

@Entity
public class Anomaly {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String columnName;

    private Double value;

    private Boolean isAnomaly;

    // The column average this value was compared against at detection
    // time. Stored (rather than recomputed later) so the explanation
    // shown to the user always matches the number the algorithm actually
    // used, even if the dataset's rows change before the anomaly is next
    // regenerated.
    private Double averageValue;

    @ManyToOne
    @JoinColumn(name = "dataset_id")
    private Dataset dataset;

    public Long getId() {
        return id;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public Boolean getIsAnomaly() {
        return isAnomaly;
    }

    public void setIsAnomaly(Boolean anomaly) {
        isAnomaly = anomaly;
    }

    public Double getAverageValue() {
        return averageValue;
    }

    public void setAverageValue(Double averageValue) {
        this.averageValue = averageValue;
    }

    public Dataset getDataset() {
        return dataset;
    }

    public void setDataset(Dataset dataset) {
        this.dataset = dataset;
    }
}