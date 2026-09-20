import { Gauge } from 'lucide-react'
import { formatNumber } from '../../utils/formatters'

export default function KpiCard({ name, value }) {
  return (
    <div className="rounded-2xl border border-border bg-surface px-5 py-4 transition-colors hover:border-cyan/30">
      <div className="flex items-center gap-2 text-text-secondary">
        <Gauge size={14} className="text-cyan" />
        <p className="text-xs font-medium uppercase tracking-wide">{name}</p>
      </div>
      <p className="mt-2 font-mono text-2xl font-semibold text-text-primary">
        {formatNumber(value)}
      </p>
    </div>
  )
}
