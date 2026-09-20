package com.riddhi.decisionlens_ai.kpi;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import jakarta.persistence.*;

@Entity
@Table(name = "kpis")
public class Kpi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String kpiName;

    private Double kpiValue;

    @ManyToOne
    @JoinColumn(name = "dataset_id")
    private Dataset dataset;

    public Kpi() {
    }

    public Kpi(String kpiName, Double kpiValue, Dataset dataset) {
        this.kpiName = kpiName;
        this.kpiValue = kpiValue;
        this.dataset = dataset;
    }

    public Long getId() {
        return id;
    }

    public String getKpiName() {
        return kpiName;
    }

    public void setKpiName(String kpiName) {
        this.kpiName = kpiName;
    }

    public Double getKpiValue() {
        return kpiValue;
    }

    public void setKpiValue(Double kpiValue) {
        this.kpiValue = kpiValue;
    }

    public Dataset getDataset() {
        return dataset;
    }

    public void setDataset(Dataset dataset) {
        this.dataset = dataset;
    }
}