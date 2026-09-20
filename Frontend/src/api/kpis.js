import { apiRequest } from './client'

/** GET /api/kpis/{datasetId} */
export function getKpis(datasetId) {
  return apiRequest(`/kpis/${datasetId}`)
}

/** GET /api/anomalies/{datasetId} */
export function getAnomalies(datasetId) {
  return apiRequest(`/anomalies/${datasetId}`)
}

/** POST /api/insights/generate/{datasetId} — triggers AI insight generation */
export function generateInsights(datasetId) {
  return apiRequest(`/insights/generate/${datasetId}`, { method: 'POST' })
}
