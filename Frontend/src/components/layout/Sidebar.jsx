import { NavLink } from 'react-router-dom'
import { LayoutGrid, Scan, FileWarning } from 'lucide-react'
import { useDatasetsContext } from '../../context/DatasetsContext'

export default function Sidebar({ isOpen, onClose }) {
  const { datasets, isLoading, error } = useDatasetsContext()

  return (
    <>
      {/* Mobile backdrop */}
      {isOpen && (
        <div
          className="fixed inset-0 z-30 bg-black/50 lg:hidden"
          onClick={onClose}
          aria-hidden="true"
        />
      )}

      <aside
        className={`fixed z-40 flex h-full w-72 flex-col border-r border-border-soft bg-surface transition-transform duration-200 lg:static lg:translate-x-0 ${
          isOpen ? 'translate-x-0' : '-translate-x-full'
        }`}
      >
        <div className="lens-glow relative border-b border-border-soft px-5 py-6">
          <div className="relative z-10 flex items-center gap-2.5">
            <div className="flex h-9 w-9 items-center justify-center rounded-xl bg-accent/15 text-accent">
              <Scan size={18} />
            </div>
            <div>
              <p className="font-display text-[15px] font-bold leading-tight text-text-primary">
                DecisionLens AI
              </p>
              <p className="text-[11px] uppercase tracking-wider text-text-muted">
                Business Intelligence
              </p>
            </div>
          </div>
        </div>

        <nav className="px-3 py-4">
          <NavLink
            to="/"
            end
            className={({ isActive }) =>
              `flex items-center gap-3 rounded-xl px-3 py-2.5 text-sm font-medium transition-colors ${
                isActive
                  ? 'bg-surface-2 text-text-primary'
                  : 'text-text-secondary hover:bg-surface-2 hover:text-text-primary'
              }`
            }
          >
            <LayoutGrid size={17} />
            Overview
          </NavLink>
        </nav>

        <div className="flex-1 overflow-y-auto px-3 pb-4">
          <p className="px-3 pb-2 text-[11px] font-semibold uppercase tracking-wider text-text-muted">
            Datasets
          </p>

          {isLoading && (
            <p className="px-3 text-sm text-text-secondary">Loading…</p>
          )}

          {error && !isLoading && (
            <div className="mx-1 flex items-start gap-2 rounded-lg bg-danger-soft px-3 py-2 text-xs text-danger">
              <FileWarning size={14} className="mt-0.5 shrink-0" />
              <span>Couldn't load datasets: {error}</span>
            </div>
          )}

          {!isLoading && !error && datasets.length === 0 && (
            <p className="px-3 text-sm text-text-secondary">
              No datasets yet — upload one to get started.
            </p>
          )}

          <ul className="space-y-1">
            {datasets.map((dataset) => (
              <li key={dataset.id}>
                <NavLink
                  to={`/dashboard/${dataset.id}`}
                  onClick={onClose}
                  className={({ isActive }) =>
                    `block rounded-xl px-3 py-2.5 transition-colors ${
                      isActive
                        ? 'bg-surface-2 ring-1 ring-inset ring-accent/30'
                        : 'hover:bg-surface-2'
                    }`
                  }
                >
                  <p className="truncate text-sm font-medium text-text-primary">
                    {dataset.fileName}
                  </p>
                  <p className="mt-0.5 font-mono text-[11px] text-text-muted">
                    {dataset.rowCount} rows · {dataset.columnCount} cols
                  </p>
                </NavLink>
              </li>
            ))}
          </ul>
        </div>
      </aside>
    </>
  )
}
