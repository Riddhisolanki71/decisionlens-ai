import { TriangleAlert } from 'lucide-react'

/**
 * Small centered confirmation modal. Used anywhere a destructive action
 * (currently: deleting a dataset) needs an explicit "are you sure" step.
 */
export default function ConfirmDialog({
  open,
  title,
  description,
  confirmLabel = 'Confirm',
  isLoading = false,
  error,
  onConfirm,
  onCancel,
}) {
  if (!open) return null

  return (
    <div
      className="fixed inset-0 z-50 flex items-center justify-center bg-black/60 px-4"
      role="dialog"
      aria-modal="true"
      onClick={onCancel}
    >
      <div
        onClick={(e) => e.stopPropagation()}
        className="w-full max-w-sm rounded-2xl border border-border bg-surface p-5 shadow-xl"
      >
        <div className="mb-3 flex items-center gap-2.5">
          <div className="flex h-9 w-9 shrink-0 items-center justify-center rounded-full bg-danger-soft text-danger">
            <TriangleAlert size={17} />
          </div>
          <h2 className="font-display text-base font-semibold text-text-primary">
            {title}
          </h2>
        </div>

        {description && (
          <p className="mb-4 text-sm text-text-secondary">{description}</p>
        )}

        {error && (
          <p className="mb-4 rounded-lg bg-danger-soft px-3 py-2 text-xs text-danger">
            {error}
          </p>
        )}

        <div className="flex justify-end gap-2">
          <button
            onClick={onCancel}
            disabled={isLoading}
            className="rounded-lg px-3.5 py-2 text-sm font-medium text-text-secondary hover:bg-surface-2 disabled:opacity-60"
          >
            Cancel
          </button>
          <button
            onClick={onConfirm}
            disabled={isLoading}
            className="rounded-lg bg-danger px-3.5 py-2 text-sm font-semibold text-bg disabled:opacity-60"
          >
            {isLoading ? 'Deleting…' : confirmLabel}
          </button>
        </div>
      </div>
    </div>
  )
}
