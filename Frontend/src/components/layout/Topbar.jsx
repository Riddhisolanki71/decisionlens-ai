import { Menu } from 'lucide-react'

export default function Topbar({ onMenuClick, title, subtitle }) {
  return (
    <header className="sticky top-0 z-20 flex items-center gap-3 border-b border-border-soft bg-bg/90 px-5 py-4 backdrop-blur">
      <button
        onClick={onMenuClick}
        className="rounded-lg p-2 text-text-secondary hover:bg-surface-2 lg:hidden"
        aria-label="Open navigation"
      >
        <Menu size={20} />
      </button>
      <div className="min-w-0">
        <h1 className="truncate font-display text-lg font-semibold text-text-primary">
          {title}
        </h1>
        {subtitle && (
          <p className="truncate text-sm text-text-secondary">{subtitle}</p>
        )}
      </div>
    </header>
  )
}
