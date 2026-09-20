import { Gauge } from 'lucide-react'
import KpiCard from './KpiCard'
import EmptyState from '../common/EmptyState'

export default function KpiGrid({ kpis }) {
  if (!kpis || kpis.length === 0) {
    return (
      <EmptyState
        icon={Gauge}
        title="No KPIs computed yet"
        description="KPIs will appear here once the backend finishes processing this dataset."
      />
    )
  }

  return (
    <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
      {kpis.map((kpi) => (
        <KpiCard key={kpi.id} name={kpi.kpiName} value={kpi.kpiValue} />
      ))}
    </div>
  )
}
