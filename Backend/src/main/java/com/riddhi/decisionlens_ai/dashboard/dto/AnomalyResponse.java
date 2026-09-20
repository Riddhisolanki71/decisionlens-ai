package com.riddhi.decisionlens_ai.dashboard.dto;

public class AnomalyResponse {

    private Long id;
    private String columnName;
    private Double value;
    private boolean isAnomaly;
    private Double averageValue;
    private String explanation;

    public AnomalyResponse(
            Long id,
            String columnName,
            Double value,
            boolean isAnomaly,
            Double averageValue) {

        this.id = id;
        this.columnName = columnName;
        this.value = value;
        this.isAnomaly = isAnomaly;
        this.averageValue = averageValue;
        this.explanation = buildExplanation(columnName, value, averageValue);
    }

    /**
     * Explains an anomaly using exactly the rule the detector applies
     * (a value is flagged when it is more than double the column
     * average) — no statistical reasoning beyond what was actually
     * calculated. Falls back to a generic sentence for anomalies
     * detected before averageValue was tracked (existing rows will
     * have it as null until the dataset's insights are regenerated).
     */
    private static String buildExplanation(
            String columnName, Double value, Double averageValue) {

        if (averageValue == null) {
            return "This value was flagged as unusually high for the "
                    + columnName + " column.";
        }

        if (averageValue == 0) {
            return "This value is unusually high — the average for the "
                    + columnName + " column is 0.";
        }

        double ratio = value / averageValue;

        return String.format(
                "This value is %.1fx the average (%.2f) for the %s column.",
                ratio, averageValue, columnName
        );
    }

    public Long getId() {
        return id;
    }

    public String getColumnName() {
        return columnName;
    }

    public Double getValue() {
        return value;
    }

    public boolean isAnomaly() {
        return isAnomaly;
    }

    public Double getAverageValue() {
        return averageValue;
    }

    public String getExplanation() {
        return explanation;
    }
}