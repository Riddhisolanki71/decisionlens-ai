import { useState } from 'react'
import { useParams, useNavigate, Link } from 'react-router-dom'
import { Gauge, TriangleAlert, Sparkles, ArrowLeft, AlertCircle } from 'lucide-react'
import { useDashboard } from '../hooks/useDashboard'
import { useDatasetsContext } from '../context/DatasetsContext'
import DatasetHeader from '../components/dashboard/DatasetHeader'
import Section from '../components/dashboard/Section'
import KpiGrid from '../components/dashboard/KpiGrid'
import AnomalyList from '../components/dashboard/AnomalyList'
import InsightsPanel from '../components/dashboard/InsightsPanel'
import Spinner from '../components/common/Spinner'
import EmptyState from '../components/common/EmptyState'
import ConfirmDialog from '../components/common/ConfirmDialog'

export default function DashboardPage() {
  const { datasetId } = useParams()
  const navigate = useNavigate()
  const {
    data,
    isLoading,
    error,
    regenerateInsights,
    isGenerating,
    generateError,
  } = useDashboard(datasetId)
  const { remove, deletingId, deleteError } = useDatasetsContext()
  const [confirmOpen, setConfirmOpen] = useState(false)

  const numericId = Number(datasetId)
  const isDeleting = deletingId === numericId

  const handleConfirmDelete = async () => {
    try {
      await remove(numericId)
      // The dataset the user was looking at no longer exists, so send
      // them back to the overview rather than leaving them on a now-dead
      // /dashboard/:id route.
      navigate('/')
    } catch {
      // dialog stays open so deleteError is visible; user can retry or cancel
    }
  }

  if (isLoading) {
    return (
      <div className="flex h-full items-center justify-center py-24">
        <Spinner label="Loading dashboard…" size={24} />
      </div>
    )
  }

  if (error) {
    return (
      <div className="mx-auto max-w-2xl px-5 py-10">
        <Link
          to="/"
          className="mb-4 inline-flex items-center gap-1.5 text-sm text-text-secondary hover:text-text-primary"
        >
          <ArrowLeft size={15} /> Back to overview
        </Link>
        <EmptyState
          icon={AlertCircle}
          title="Couldn't load this dataset"
          description={error}
        />
      </div>
    )
  }

  return (
    <div className="mx-auto max-w-5xl space-y-6 px-5 py-8 sm:px-8">
      <Link
        to="/"
        className="inline-flex items-center gap-1.5 text-sm text-text-secondary hover:text-text-primary"
      >
        <ArrowLeft size={15} /> Back to overview
      </Link>

      <DatasetHeader
        dataset={data?.dataset}
        onDeleteClick={() => setConfirmOpen(true)}
      />

      <Section icon={Gauge} title="Key metrics">
        <KpiGrid kpis={data?.kpis} />
      </Section>

      <Section icon={TriangleAlert} title="Anomalies">
        <AnomalyList anomalies={data?.anomalies} />
      </Section>

      <Section icon={Sparkles} title="AI insights">
        <InsightsPanel
          insights={data?.insights}
          onGenerate={regenerateInsights}
          isGenerating={isGenerating}
          generateError={generateError}
        />
      </Section>

      <ConfirmDialog
        open={confirmOpen}
        title="Delete this dataset?"
        description={`"${data?.dataset?.fileName}" and all of its KPIs, anomalies, and insights will be permanently removed. This can't be undone.`}
        confirmLabel="Delete dataset"
        isLoading={isDeleting}
        error={deleteError}
        onConfirm={handleConfirmDelete}
        onCancel={() => setConfirmOpen(false)}
      />
    </div>
  )
}
