# DecisionLens AI — Frontend

React + Vite frontend for DecisionLens AI, a CSV analytics dashboard.
This is the **frontend only** — it expects your Spring Boot backend to already
be running and reachable (default: `http://localhost:8081`).

## Tech stack

- React 18 + Vite
- React Router (client-side routing between the overview and per-dataset dashboard)
- Tailwind CSS v4 (design tokens defined in `src/index.css`)
- lucide-react (icons)

No mock data, no fake API layer — every screen calls your real backend through
the service functions in `src/api/`.

## Getting started

```bash
npm install
npm run dev
```

The app runs at `http://localhost:5173` by default and expects the backend at
`http://localhost:8081/api`.

If your backend runs somewhere else, copy `.env.example` to `.env` and set
`VITE_API_BASE_URL` accordingly:

```bash
cp .env.example .env
# then edit .env
```

## Project structure

```
src/
├── api/                  # One file per backend resource; client.js holds the
│                          # single base URL + fetch wrapper everything else uses
│   ├── client.js
│   ├── datasets.js
│   ├── dashboard.js
│   └── kpis.js            # kpis, anomalies, generate-insights
├── context/
│   └── DatasetsContext.jsx  # shares the dataset list/upload state between
│                             # the sidebar and the home page
├── hooks/
│   ├── useDatasets.js     # list + upload state
│   └── useDashboard.js    # per-dataset dashboard state + regenerate insights
├── components/
│   ├── layout/            # Sidebar, Topbar
│   ├── upload/             # UploadDropzone
│   ├── datasets/           # DatasetList, DatasetListItem
│   ├── dashboard/          # DatasetHeader, KpiGrid/KpiCard, AnomalyList,
│   │                        # InsightsPanel, Section
│   └── common/             # Spinner, EmptyState, Badge
├── pages/
│   ├── HomePage.jsx        # landing + upload + dataset list
│   └── DashboardPage.jsx   # KPIs, anomalies, insights for one dataset
├── utils/formatters.js     # date/number formatting
├── App.jsx                 # layout shell + routes
└── main.jsx                 # entry point, router setup
```

## API endpoints this frontend calls

| Function | Method | Endpoint |
|---|---|---|
| `getDatasets()` | GET | `/api/datasets` |
| `getDataset(id)` | GET | `/api/datasets/{id}` |
| `uploadDataset(file)` | POST | `/api/datasets/upload` (multipart, field name `file`) |
| `getDashboard(id)` | GET | `/api/dashboard/{id}` |
| `getKpis(id)` | GET | `/api/kpis/{id}` |
| `getAnomalies(id)` | GET | `/api/anomalies/{id}` |
| `generateInsights(id)` | POST | `/api/insights/generate/{id}` |

## One thing to double-check against your backend

`uploadDataset` sends the file under the multipart field name **`file`**
(`formData.append('file', file)`). If your Spring controller's
`@RequestParam MultipartFile` parameter is named something else (e.g.
`csvFile`), update that one line in `src/api/datasets.js` — it's the only
place that needs to change.

## Build for production

```bash
npm run build
npm run preview   # serve the production build locally to sanity-check it
```
