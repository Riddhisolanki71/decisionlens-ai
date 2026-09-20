import { apiRequest } from './client'

/**
 * GET /api/dashboard/{datasetId}
 * Returns { dataset, kpis, anomalies, insights } in one call.
 * This is the primary call the dashboard page uses; the narrower
 * /kpis, /anomalies endpoints (kpis.js) exist for cases where a
 * component only needs one slice and shouldn't refetch everything.
 */
export function getDashboard(datasetId) {
  return apiRequest(`/dashboard/${datasetId}`)
}
