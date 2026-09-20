# DecisionLens AI

A CSV analytics platform: upload a business dataset and get key metrics,
anomaly detection, and plain-language insights on an interactive
dashboard.

## Features

- CSV upload with full validation before anything is saved
- Dataset and row storage (MySQL)
- Automatic KPI calculation (row/column counts, totals, averages, min, max)
- Anomaly detection on numeric columns
- Auto-generated, plain-language insights
- Dataset deletion (cascades cleanly through all related records)
- Interactive React dashboard with loading, empty, and error states

## Tech stack

**Backend:** Java 21, Spring Boot, Spring Data JPA, MySQL, OpenCSV, Maven

**Frontend:** React, Vite, Tailwind CSS, React Router, lucide-react

## Architecture

```
Frontend (React)
      |
      v
REST API
      |
      v
Spring Boot Controllers
      |
      v
Services
      |
      v
Repositories
      |
      v
MySQL
```

**Dataset processing pipeline:**

```
CSV Upload
    |
    v
Validation
    |
    v
Dataset Storage
    |
    v
Row Storage
    |
    v
Column Mapping
    |
    v
KPI Calculation
    |
    v
Anomaly Detection
    |
    v
Insight Generation (on request)
    |
    v
Dashboard
```

Full details, including entity relationships and design rationale, are in
[`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md).

## API endpoints

Full reference with request/response examples:
[`docs/API_DESIGN.md`](docs/API_DESIGN.md).

| Method | Path | Purpose |
|---|---|---|
| POST | `/api/datasets/upload` | Upload and validate a CSV |
| GET | `/api/datasets` | List all datasets |
| GET | `/api/datasets/{id}` | Get one dataset |
| DELETE | `/api/datasets/{id}` | Delete a dataset and all related records |
| GET | `/api/dashboard/{id}` | Full dashboard payload (dataset + KPIs + anomalies + insights) |
| GET | `/api/kpis/{id}` | KPIs for a dataset |
| GET | `/api/anomalies/{id}` | Anomalies for a dataset |
| GET | `/api/insights/{id}` | Insights for a dataset |
| POST | `/api/insights/generate/{id}` | Regenerate all insights for a dataset |

## How to run

### 1. MySQL

Create the database:

```sql
CREATE DATABASE decisionlens_ai;
```

### 2. Backend

```bash
cd decisionlens-ai
cp src/main/resources/application.properties src/main/resources/application.properties
```

Set your database credentials as environment variables before starting
the app (do **not** put real credentials directly in
`application.properties` — it's gitignored on purpose):

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
./mvnw spring-boot:run
```

The backend starts on `http://localhost:8081`.

### 3. Frontend

```bash
cd decisionlens-frontend
npm install
npm run dev
```

The frontend starts on `http://localhost:5173` and expects the backend
at `http://localhost:8081/api` (override with `VITE_API_BASE_URL` if
needed — see the frontend's own README).

## Example CSV

Column 0 is treated as text; every other column must be numeric.

```csv
product,price,quantity
Laptop,999.99,5
Mouse,25.50,50
Keyboard,45.00,30
Monitor,199.99,15
```

## Future improvements

- LLM-powered natural language insights and question-answering over a
  dataset (the current insights are template-generated from computed
  KPIs, not model-generated)
- Richer anomaly explanations (e.g. statistical methods beyond the
  current "more than double the average" rule)
- Deployment (e.g. a hosted demo)
- Support for additional file formats (Excel, etc.)

These are explicitly **not** implemented yet — see
[`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md) for what the current
version actually does.
