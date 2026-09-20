import { FileSpreadsheet, Rows3, Columns3, CalendarClock, Trash2 } from 'lucide-react'
import { formatDateTime } from '../../utils/formatters'

export default function DatasetHeader({ dataset, onDeleteClick }) {
  if (!dataset) return null

  const stats = [
    { icon: Rows3, label: 'Rows', value: dataset.rowCount },
    { icon: Columns3, label: 'Columns', value: dataset.columnCount },
    {
      icon: CalendarClock,
      label: 'Uploaded',
      value: formatDateTime(dataset.uploadedAt),
    },
  ]

  return (
    <div className="lens-glow relative overflow-hidden rounded-2xl border border-border bg-surface px-6 py-5">
      <div className="relative z-10 flex flex-col gap-4 sm:flex-row sm:items-center sm:justify-between">
        <div className="flex items-center gap-3">
          <div className="flex h-11 w-11 shrink-0 items-center justify-center rounded-xl bg-accent/15 text-accent">
            <FileSpreadsheet size={20} />
          </div>
          <div>
            <p className="font-display text-lg font-semibold text-text-primary">
              {dataset.fileName}
            </p>
            <p className="text-sm text-text-secondary">Dataset #{dataset.id}</p>
          </div>
        </div>

        <div className="flex flex-wrap items-center gap-5">
          {stats.map(({ icon: Icon, label, value }) => (
            <div key={label} className="flex items-center gap-2">
              <Icon size={15} className="text-text-muted" />
              <div>
                <p className="font-mono text-sm font-semibold text-text-primary">
                  {value}
                </p>
                <p className="text-[11px] text-text-muted">{label}</p>
              </div>
            </div>
          ))}

          {onDeleteClick && (
            <button
              onClick={onDeleteClick}
              aria-label="Delete dataset"
              className="flex items-center gap-1.5 rounded-lg border border-border px-3 py-2 text-xs font-medium text-text-secondary transition-colors hover:border-danger/40 hover:bg-danger-soft hover:text-danger"
            >
              <Trash2 size={14} />
              Delete
            </button>
          )}
        </div>
      </div>
    </div>
  )
}
