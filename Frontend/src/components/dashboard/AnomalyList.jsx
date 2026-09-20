import { ShieldCheck, TriangleAlert } from 'lucide-react'
import { formatNumber } from '../../utils/formatters'
import EmptyState from '../common/EmptyState'

export default function AnomalyList({ anomalies }) {
  const flagged = (anomalies || []).filter((a) => a.isAnomaly !== false)

  if (flagged.length === 0) {
    return (
      <EmptyState
        icon={ShieldCheck}
        title="No anomalies detected"
        description="Every value in this dataset falls within the expected range."
      />
    )
  }

  return (
    <ul className="space-y-2.5">
      {flagged.map((anomaly) => (
        <li
          key={anomaly.id}
          className="flex items-center justify-between gap-4 rounded-xl border border-danger/25 bg-danger-soft px-4 py-3"
        >
          <div className="flex items-start gap-3">
            <TriangleAlert size={16} className="mt-0.5 shrink-0 text-danger" />
            <div>
              <p className="text-sm font-medium text-text-primary">
                {anomaly.columnName}
              </p>
              {/* Backend-computed, honest explanation of *why* this was
                  flagged (based on the actual rule the detector applies) -
                  falls back to a generic line if the backend didn't send one. */}
              <p className="text-xs text-text-secondary">
                {anomaly.explanation ||
                  'Unusual value detected in this column.'}
              </p>
            </div>
          </div>
          <span className="shrink-0 font-mono text-sm font-semibold text-danger">
            {formatNumber(anomaly.value)}
          </span>
        </li>
      ))}
    </ul>
  )
}
