import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import {
  FileSpreadsheet,
  Rows3,
  Columns3,
  Clock,
  ChevronRight,
  Trash2,
} from 'lucide-react'
import { formatDateTime } from '../../utils/formatters'
import ConfirmDialog from '../common/ConfirmDialog'
import { useDatasetsContext } from '../../context/DatasetsContext'

export default function DatasetListItem({ dataset }) {
  const navigate = useNavigate()
  const { remove, deletingId, deleteError } = useDatasetsContext()
  const [confirmOpen, setConfirmOpen] = useState(false)

  const isDeleting = deletingId === dataset.id

  const handleConfirmDelete = async () => {
    try {
      await remove(dataset.id)
      setConfirmOpen(false)
    } catch {
      // dialog stays open so deleteError is visible; user can retry or cancel
    }
  }

  return (
    <>
      <div
        onClick={() => navigate(`/dashboard/${dataset.id}`)}
        onKeyDown={(e) => {
          if (e.key === 'Enter') navigate(`/dashboard/${dataset.id}`)
        }}
        role="button"
        tabIndex={0}
        className="group flex w-full cursor-pointer items-center justify-between rounded-2xl border border-border bg-surface px-5 py-4 text-left transition-colors hover:border-accent/40 hover:bg-surface-2"
      >
        <div className="flex min-w-0 items-center gap-4">
          <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-xl bg-cyan-soft text-cyan">
            <FileSpreadsheet size={18} />
          </div>
          <div className="min-w-0">
            <p className="truncate font-medium text-text-primary">
              {dataset.fileName}
            </p>
            <div className="mt-1 flex flex-wrap items-center gap-x-4 gap-y-1 font-mono text-xs text-text-secondary">
              <span className="flex items-center gap-1">
                <Rows3 size={13} /> {dataset.rowCount} rows
              </span>
              <span className="flex items-center gap-1">
                <Columns3 size={13} /> {dataset.columnCount} cols
              </span>
              <span className="flex items-center gap-1">
                <Clock size={13} /> {formatDateTime(dataset.uploadedAt)}
              </span>
            </div>
          </div>
        </div>

        <div className="flex shrink-0 items-center gap-1">
          <button
            onClick={(e) => {
              e.stopPropagation()
              setConfirmOpen(true)
            }}
            aria-label={`Delete ${dataset.fileName}`}
            className="rounded-lg p-2 text-text-muted opacity-0 transition-opacity hover:bg-danger-soft hover:text-danger group-hover:opacity-100 focus-visible:opacity-100"
          >
            <Trash2 size={16} />
          </button>
          <ChevronRight
            size={18}
            className="text-text-muted transition-transform group-hover:translate-x-0.5 group-hover:text-accent"
          />
        </div>
      </div>

      <ConfirmDialog
        open={confirmOpen}
        title="Delete this dataset?"
        description={`"${dataset.fileName}" and all of its KPIs, anomalies, and insights will be permanently removed. This can't be undone.`}
        confirmLabel="Delete dataset"
        isLoading={isDeleting}
        error={deleteError}
        onConfirm={handleConfirmDelete}
        onCancel={() => setConfirmOpen(false)}
      />
    </>
  )
}
