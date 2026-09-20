import { apiRequest } from './client'

/** GET /api/datasets — list of all uploaded datasets */
export function getDatasets() {
  return apiRequest('/datasets')
}

/** GET /api/datasets/{id} — a single dataset's metadata */
export function getDataset(datasetId) {
  return apiRequest(`/datasets/${datasetId}`)
}

/**
 * POST /api/datasets/upload — upload a CSV file.
 * Sent as multipart/form-data under the field name "file", which is the
 * conventional Spring Boot MultipartFile parameter name for this kind of
 * endpoint. If your backend expects a different field name, change it here
 * — this is the only place that needs to know about it.
 */
export function uploadDataset(file) {
  const formData = new FormData()
  formData.append('file', file)

  return apiRequest('/datasets/upload', {
    method: 'POST',
    body: formData,
  })
}

/** DELETE /api/datasets/{id} — deletes the dataset and all related records */
export function deleteDataset(datasetId) {
  return apiRequest(`/datasets/${datasetId}`, { method: 'DELETE' })
}
