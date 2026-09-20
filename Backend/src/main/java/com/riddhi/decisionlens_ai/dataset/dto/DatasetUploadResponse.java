package com.riddhi.decisionlens_ai.dataset.dto;

import java.time.LocalDateTime;

public class DatasetUploadResponse {

    private Long id;
    private String fileName;
    private int rowCount;
    private int columnCount;
    private LocalDateTime uploadedAt;

    public DatasetUploadResponse() {
    }

    public DatasetUploadResponse(
            Long id,
            String fileName,
            int rowCount,
            int columnCount,
            LocalDateTime uploadedAt
    ) {
        this.id = id;
        this.fileName = fileName;
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.uploadedAt = uploadedAt;
    }

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public int getRowCount() {
        return rowCount;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }
}