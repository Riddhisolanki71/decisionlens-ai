package com.riddhi.decisionlens_ai.dashboard.dto;

public class InsightResponse {

    private Long id;
    private String message;

    public InsightResponse(Long id, String message) {
        this.id = id;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }
}