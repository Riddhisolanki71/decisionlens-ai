package com.riddhi.decisionlens_ai.dataset.data;

import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import jakarta.persistence.*;

@Entity
@Table(name = "dataset_rows")
public class DatasetRow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "dataset_id")
    private Dataset dataset;

    @Lob
    private String rowData;

    public DatasetRow() {
    }

    public DatasetRow(Dataset dataset, String rowData) {
        this.dataset = dataset;
        this.rowData = rowData;
    }

    public Long getId() {
        return id;
    }

    public Dataset getDataset() {
        return dataset;
    }

    public String getRowData() {
        return rowData;
    }
}