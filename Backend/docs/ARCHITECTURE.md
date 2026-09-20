# DecisionLens AI — Architecture

## Overview

DecisionLens AI is a CSV analytics platform. A user uploads a CSV dataset;
the backend validates it, stores it, computes KPIs, detects anomalies, and
generates plain-language insights. A React dashboard displays all of it.

This document describes the architecture **as actually implemented**, not
as originally planned — some early ideas (a `/mapping` submission endpoint,
a `/v1` API prefix, an "ask a question" endpoint) were part of initial
planning but are not part of the current build. See "Future Improvements"
in the root `README.md` for what's genuinely still ahead.

## Layered architecture

```
Frontend (React)
      |
      v
REST API (Spring Boot @RestController)
      |
      v
Services (business logic)
      |
      v
Repositories (Spring Data JPA)
      |
      v
MySQL
```

Each feature (dataset, kpi, anomaly, insight, dashboard) is organized as
its own package containing its own controller, service, entity, and
repository — package-by-feature rather than package-by-layer. This keeps
everything related to, say, anomaly detection in one place instead of
spread across generic `controllers/`, `services/` folders shared by the
whole app.

## Dataset processing pipeline

This is the sequence that runs on every CSV upload:

```
CSV Upload
    |
    v
Validation (structure, empty values, numeric columns)
    |
    v      -- invalid --> reject, nothing is saved
    v
Dataset Storage        (datasets table)
    |
    v
Row Storage             (dataset_rows table)
    |
    v
Column Mapping          (column_mappings table)
    |
    v
KPI Calculation         (kpis table)
    |
    v
Anomaly Detection       (anomalies table)
    |
    v
Dashboard (on demand)
```

Insight generation is a separate, explicit step the user (or frontend)
triggers via `POST /api/insights/generate/{datasetId}` — it is not part
of the automatic upload pipeline.

### Validation happens before anything is saved

The entire CSV is read and validated in memory first. Only if every row
passes (correct column count, no empty cells, numeric columns actually
numeric) does the service create and save the `Dataset` row, then the
`DatasetRow` records, then the column mappings. An invalid file never
creates a partial dataset.

### The current schema assumption

Column 0 of every CSV is treated as text (e.g. a product or category
name); every other column must be numeric. This keeps CSV validation and
KPI calculation simple and predictable. It's a deliberate V1 scope
boundary, not an oversight — see "Future Improvements" for what a more
flexible schema would require.

## Entity relationships

```
Dataset (1) ---- (many) DatasetRow
Dataset (1) ---- (many) ColumnMapping
Dataset (1) ---- (many) Kpi
Dataset (1) ---- (many) Anomaly
Dataset (1) ---- (many) Insight
```

Each child entity holds a `@ManyToOne` back to `Dataset`; `Dataset` itself
has no inverse `@OneToMany` collection, so JPA does not cascade deletes
automatically. Deleting a dataset explicitly removes its rows, mappings,
KPIs, anomalies, and insights (in that order) inside one transaction —
see `DatasetService.deleteDataset()`.

## Design decisions

- **Monolithic Spring Boot app** — the right choice at this scale; a
  distributed architecture would add operational complexity with no
  benefit for a single-user analytics tool.
- **Deterministic analytics kept separate from AI-generated content** —
  KPI/anomaly calculation is pure math with no external dependency;
  insight generation (currently template-based, LLM-backed insights are
  a planned future addition) is isolated in its own service so the two
  can evolve independently.
- **Anomaly detection is a simple, explainable rule**: a value is flagged
  when it's more than double the column's average. This is intentionally
  simple rather than a full statistical model (e.g. z-scores), and the
  API is honest about that — `AnomalyResponse.explanation` states the
  actual rule and the actual average used, not invented statistical
  language.
- **DTOs on the dashboard response** (`KpiResponse`, `AnomalyResponse`,
  `InsightResponse`) decouple the API shape from the JPA entities for
  those three resources. Note: `GET /api/datasets` and
  `GET /api/datasets/{id}` currently return the `Dataset` entity
  directly rather than a DTO — a known, minor inconsistency worth
  cleaning up in a future pass, not changed here to avoid an
  unrequested refactor.

## Technology stack

Backend: Java 21, Spring Boot, Spring Data JPA, MySQL, OpenCSV, Maven.
Frontend: React, Vite, Tailwind CSS, React Router, lucide-react.
