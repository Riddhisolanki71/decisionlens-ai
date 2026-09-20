export default function Section({ icon: Icon, title, children }) {
  return (
    <section className="rounded-2xl border border-border bg-surface/60 p-5 sm:p-6">
      <div className="mb-4 flex items-center gap-2">
        {Icon && <Icon size={16} className="text-text-secondary" />}
        <h2 className="font-display text-base font-semibold text-text-primary">
          {title}
        </h2>
      </div>
      {children}
    </section>
  )
}
