import { createContext, useContext } from 'react'
import { useDatasets } from '../hooks/useDatasets'

const DatasetsContext = createContext(null)

/**
 * Wraps the useDatasets hook in a context so the sidebar (which lists
 * datasets) and the home page (which also lists + uploads datasets)
 * share one fetch instead of each maintaining a separate copy that can
 * drift out of sync.
 */
export function DatasetsProvider({ children }) {
  const value = useDatasets()
  return (
    <DatasetsContext.Provider value={value}>
      {children}
    </DatasetsContext.Provider>
  )
}

export function useDatasetsContext() {
  const ctx = useContext(DatasetsContext)
  if (!ctx) {
    throw new Error('useDatasetsContext must be used within a DatasetsProvider')
  }
  return ctx
}
