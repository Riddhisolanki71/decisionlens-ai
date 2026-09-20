import { useCallback, useEffect, useState } from 'react'
import { getDashboard } from '../api/dashboard'
import { generateInsights } from '../api/kpis'

/**
 * Owns everything the dashboard page needs for one dataset:
 * dataset metadata, KPIs, anomalies, insights, plus the
 * "generate insights" action and its own loading state
 * (separate from the page's initial load spinner).
 */
export function useDashboard(datasetId) {
  const [data, setData] = useState(null)
  const [isLoading, setIsLoading] = useState(true)
  const [error, setError] = useState(null)
  const [isGenerating, setIsGenerating] = useState(false)
  const [generateError, setGenerateError] = useState(null)

  const refresh = useCallback(async () => {
    if (!datasetId) return
    setIsLoading(true)
    setError(null)
    try {
      const result = await getDashboard(datasetId)
      setData(result)
    } catch (err) {
      setError(err.message)
    } finally {
      setIsLoading(false)
    }
  }, [datasetId])

  useEffect(() => {
    refresh()
  }, [refresh])

  const regenerateInsights = useCallback(async () => {
    if (!datasetId) return
    setIsGenerating(true)
    setGenerateError(null)
    try {
      await generateInsights(datasetId)
      await refresh()
    } catch (err) {
      setGenerateError(err.message)
    } finally {
      setIsGenerating(false)
    }
  }, [datasetId, refresh])

  return {
    data,
    isLoading,
    error,
    refresh,
    regenerateInsights,
    isGenerating,
    generateError,
  }
}
