import { Database, AlertCircle } from 'lucide-react'
import DatasetListItem from './DatasetListItem'
import EmptyState from '../common/EmptyState'
import Spinner from '../common/Spinner'

export default function DatasetList({ datasets, isLoading, error }) {
  if (isLoading) {
    return (
      <div className="flex justify-center py-10">
        <Spinner label="Loading your datasets…" />
      </div>
    )
  }

  if (error) {
    return (
      <EmptyState
        icon={AlertCircle}
        title="Couldn't load datasets"
        description={error}
      />
    )
  }

  if (datasets.length === 0) {
    return (
      <EmptyState
        icon={Database}
        title="No datasets uploaded yet"
        description="Upload a CSV or Excel file above to see KPIs, anomalies, and AI insights."
      />
    )
  }

  return (
    <div className="space-y-3">
      {datasets.map((dataset) => (
        <DatasetListItem key={dataset.id} dataset={dataset} />
      ))}
    </div>
  )
}
