import { Loader2 } from 'lucide-react'

export default function Spinner({ label, size = 20 }) {
  return (
    <div className="flex items-center gap-2 text-text-secondary">
      <Loader2 size={size} className="animate-spin text-cyan" />
      {label && <span className="text-sm">{label}</span>}
    </div>
  )
}
