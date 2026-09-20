import { useCallback, useEffect, useState } from 'react'
import { getDatasets, uploadDataset, deleteDataset } from '../api/datasets'

/**
 * Owns the "list of datasets" state: fetching, loading/error flags,
 * and uploading a new file (which then refreshes the list).
 *
 * Kept as a hook rather than duplicating this logic in every component
 * that needs the dataset list (sidebar, home page, etc.).
 */
export function useDatasets() {
  const [datasets, setDatasets] = useState([])
  const [isLoading, setIsLoading] = useState(true)
  const [error, setError] = useState(null)
  const [isUploading, setIsUploading] = useState(false)
  const [uploadError, setUploadError] = useState(null)
  // Tracks which dataset id is currently being deleted (or null), rather
  // than one global boolean, so only that item's UI shows a busy state.
  const [deletingId, setDeletingId] = useState(null)
  const [deleteError, setDeleteError] = useState(null)

  const refresh = useCallback(async () => {
    setIsLoading(true)
    setError(null)
    try {
      const data = await getDatasets()
      setDatasets(data || [])
    } catch (err) {
      setError(err.message)
    } finally {
      setIsLoading(false)
    }
  }, [])

  useEffect(() => {
    refresh()
  }, [refresh])

  const upload = useCallback(
    async (file) => {
      setIsUploading(true)
      setUploadError(null)
      try {
        const newDataset = await uploadDataset(file)
        await refresh()
        return newDataset
      } catch (err) {
        setUploadError(err.message)
        throw err
      } finally {
        setIsUploading(false)
      }
    },
    [refresh],
  )

  const remove = useCallback(
    async (datasetId) => {
      setDeletingId(datasetId)
      setDeleteError(null)
      try {
        await deleteDataset(datasetId)
        await refresh()
      } catch (err) {
        setDeleteError(err.message)
        throw err
      } finally {
        setDeletingId(null)
      }
    },
    [refresh],
  )

  return {
    datasets,
    isLoading,
    error,
    refresh,
    upload,
    isUploading,
    uploadError,
    remove,
    deletingId,
    deleteError,
  }
}
