/** "2026-08-30T15:42:54.974211" -> "Aug 30, 2026 · 3:42 PM" */
export function formatDateTime(isoString) {
  if (!isoString) return '—'
  const date = new Date(isoString)
  if (Number.isNaN(date.getTime())) return isoString

  const datePart = date.toLocaleDateString(undefined, {
    month: 'short',
    day: 'numeric',
    year: 'numeric',
  })
  const timePart = date.toLocaleTimeString(undefined, {
    hour: 'numeric',
    minute: '2-digit',
  })
  return `${datePart} · ${timePart}`
}

/** 33333.333 -> "33,333.33"  |  6 -> "6" */
export function formatNumber(value) {
  if (value === null || value === undefined || Number.isNaN(value)) return '—'
  const isWhole = Number.isInteger(value)
  return value.toLocaleString(undefined, {
    minimumFractionDigits: isWhole ? 0 : 2,
    maximumFractionDigits: 2,
  })
}
