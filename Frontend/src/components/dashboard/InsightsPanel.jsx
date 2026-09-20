import { Sparkles, Wand2, AlertCircle } from 'lucide-react'
import EmptyState from '../common/EmptyState'
import Spinner from '../common/Spinner'

export default function InsightsPanel({
  insights,
  onGenerate,
  isGenerating,
  generateError,
}) {
  const hasInsights = insights && insights.length > 0

  return (
    <div>
      <div className="mb-4 flex items-center justify-between gap-3">
        <p className="text-sm text-text-secondary">
          AI-generated summary of what this dataset is telling you.
        </p>
        <button
          onClick={onGenerate}
          disabled={isGenerating}
          className="flex shrink-0 items-center gap-1.5 rounded-lg bg-accent px-3.5 py-2 text-sm font-semibold text-bg transition-opacity disabled:opacity-60"
        >
          <Wand2 size={15} />
          {isGenerating ? 'Generating…' : 'Generate insights'}
        </button>
      </div>

      {isGenerating && (
        <div className="mb-4">
          <Spinner label="Asking the model to analyze this dataset…" />
        </div>
      )}

      {generateError && (
        <div className="mb-4 flex items-center gap-2 rounded-xl bg-danger-soft px-4 py-2.5 text-sm text-danger">
          <AlertCircle size={16} />
          {generateError}
        </div>
      )}

      {!hasInsights && !isGenerating ? (
        <EmptyState
          icon={Sparkles}
          title="No insights generated yet"
          description="Click “Generate insights” to have the AI summarize this dataset in plain language."
        />
      ) : (
        <ul className="space-y-3">
          {insights.map((insight) => (
            <li
              key={insight.id}
              className="flex items-start gap-3 rounded-xl border border-accent/20 bg-accent-soft px-4 py-3.5"
            >
              <Sparkles size={16} className="mt-0.5 shrink-0 text-accent" />
              <p className="text-sm leading-relaxed text-text-primary">
                {insight.message}
              </p>
            </li>
          ))}
        </ul>
      )}
    </div>
  )
}
