# DecisionLens AI — API Reference

Base URL: `http://localhost:8081/api`

All error responses use the shape `{"message": "..."}`. Validation errors
(bad CSV, missing file, etc.) return `400`; "not found" errors return
`404` (see `GlobalExceptionHandler`).

## Datasets — `/api/datasets`

### Upload a dataset
`POST /api/datasets/upload`

Multipart form data, field name `file`. Only `.csv` files are accepted.

**Validates (before anything is saved):**
- file present and non-empty
- `.csv` extension
- header row present
- every data row has the same number of columns as the header
- no empty cell values
- every column after column 0 contains a numeric value
- at least one data row exists

**Response** `200`:
```json
{
  "id": 6,
  "fileName": "sales.csv",
  "rowCount": 3,
  "columnCount": 3,
  "uploadedAt": "2026-08-30T15:42:54.974211"
}
```

**Response** `400` (example):
```json
{ "message": "Invalid CSV: row 3, column 'price' must contain a numeric value." }
```

### List all datasets
`GET /api/datasets` → `200`, array of `Dataset` entities.

### Get one dataset
`GET /api/datasets/{datasetId}` → `200` `Dataset`, or `404` if it doesn't exist.

### Delete a dataset
`DELETE /api/datasets/{datasetId}`

Deletes the dataset and every row, column mapping, KPI, anomaly, and
insight that belongs to it. `404` if the dataset doesn't exist.

**Response** `200`:
```json
{ "message": "Dataset deleted successfully." }
```

## KPIs — `/api/kpis`

`GET /api/kpis/{datasetId}` — all KPIs already computed for a dataset.

`GET /api/kpis` — every KPI across every dataset.

The following are computed automatically after upload, but can also be
triggered manually (e.g. to recompute a single KPI):

| Method | Path | Computes |
|---|---|---|
| POST | `/api/kpis/row-count/{datasetId}` | Row Count |
| POST | `/api/kpis/column-count/{datasetId}` | Column Count |
| POST | `/api/kpis/stored-row-count/{datasetId}` | Stored Row Count |
| POST | `/api/kpis/total/{datasetId}/{columnName}` | Total for a numeric column |
| POST | `/api/kpis/average/{datasetId}/{columnName}` | Average for a numeric column |
| POST | `/api/kpis/max/{datasetId}/{columnName}` | Maximum for a numeric column |
| POST | `/api/kpis/min/{datasetId}/{columnName}` | Minimum for a numeric column |

Each returns the created/updated `Kpi` object: `{ id, kpiName, kpiValue, dataset }`.

## Anomalies — `/api/anomalies`

`GET /api/anomalies/{datasetId}` — all anomalies detected for a dataset.

`POST /api/anomalies/{datasetId}/{columnName}` — (re)runs anomaly detection
for one numeric column. A value is flagged when it is **more than double
the column's average** — this is the actual rule; no other statistical
method is applied.

Both return `Anomaly` objects. When fetched via the dashboard endpoint
below, each anomaly also includes a computed, honest explanation (see
`AnomalyResponse`).

## Insights — `/api/insights`

`GET /api/insights/{datasetId}` — all insights generated for a dataset.

`POST /api/insights/generate/{datasetId}` — regenerates every insight for
a dataset (summary + one per KPI + anomaly summary) in one call. Clears
previously generated insights first, so calling this repeatedly does not
create duplicates.

Narrower generation endpoints (used internally by `generate`, but also
callable directly):
- `POST /api/insights/summary/{datasetId}` — "Dataset contains N rows and M columns."
- `POST /api/insights/kpi/{datasetId}/{kpiName}` — a sentence for one specific KPI
- `POST /api/insights/anomaly/{datasetId}` — a summary sentence about anomalies

## Dashboard — `/api/dashboard`

`GET /api/dashboard/{datasetId}` — everything the frontend needs in one
call.

```json
{
  "dataset": { "id": 6, "fileName": "sales.csv", "rowCount": 3, "columnCount": 3, "uploadedAt": "..." },
  "kpis": [ { "id": 5, "kpiName": "Average price", "kpiValue": 33333.33 } ],
  "anomalies": [
    {
      "id": 1,
      "columnName": "price",
      "value": 999999,
      "isAnomaly": true,
      "averageValue": 312.5,
      "explanation": "This value is 3199.3x the average (312.50) for the price column."
    }
  ],
  "insights": [ { "id": 36, "message": "Dataset contains 3 rows and 3 columns." } ]
}
```

`404` if the dataset doesn't exist.
