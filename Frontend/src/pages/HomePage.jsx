import { Scan } from 'lucide-react'
import UploadDropzone from '../components/upload/UploadDropzone'
import DatasetList from '../components/datasets/DatasetList'
import { useDatasetsContext } from '../context/DatasetsContext'

export default function HomePage() {
  const { datasets, isLoading, error, upload, isUploading, uploadError } =
    useDatasetsContext()

  return (
    <div className="mx-auto max-w-4xl px-5 py-10 sm:px-8">
      {/* Hero */}
      <section className="lens-glow relative mb-10 overflow-hidden rounded-3xl border border-border bg-surface px-6 py-12 text-center sm:px-10">
        <div className="relative z-10">
          <div className="mx-auto mb-5 flex h-14 w-14 items-center justify-center rounded-2xl bg-accent/15 text-accent">
            <Scan size={26} />
          </div>
          <h1 className="font-display text-3xl font-bold text-text-primary sm:text-4xl">
            DecisionLens AI
          </h1>
          <p className="mx-auto mt-3 max-w-lg text-text-secondary">
            Upload your CSV data and discover key metrics, anomalies, and
            intelligent insights.
          </p>
        </div>
      </section>

      {/* Upload */}
      <section className="mb-10">
        <h2 className="mb-3 font-display text-sm font-semibold uppercase tracking-wide text-text-muted">
          Upload a dataset
        </h2>
        <UploadDropzone
          onUpload={upload}
          isUploading={isUploading}
          error={uploadError}
        />
      </section>

      {/* Dataset list */}
      <section>
        <h2 className="mb-3 font-display text-sm font-semibold uppercase tracking-wide text-text-muted">
          Your datasets
        </h2>
        <DatasetList datasets={datasets} isLoading={isLoading} error={error} />
      </section>
    </div>
  )
}
