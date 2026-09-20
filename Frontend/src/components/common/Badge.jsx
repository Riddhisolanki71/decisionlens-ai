const TONES = {
  neutral: 'bg-surface-2 text-text-secondary border-border-soft',
  danger: 'bg-danger-soft text-danger border-danger/30',
  success: 'bg-cyan-soft text-cyan border-cyan/30',
}

export default function Badge({ children, tone = 'neutral' }) {
  return (
    <span
      className={`inline-flex items-center gap-1.5 rounded-full border px-2.5 py-1 text-xs font-medium ${TONES[tone]}`}
    >
      {children}
    </span>
  )
}
