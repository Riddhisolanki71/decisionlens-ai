import { useCallback, useRef, useState } from 'react'
import {
  UploadCloud,
  FileSpreadsheet,
  X,
  CheckCircle2,
  AlertCircle,
} from 'lucide-react'
import Spinner from '../common/Spinner'

/**
 * Drag-and-drop + click-to-browse CSV upload area.
 *
 * Handles file selection and displays validation/upload errors.
 */
export default function UploadDropzone({ onUpload, isUploading, error }) {
  const [isDragging, setIsDragging] = useState(false)
  const [selectedFile, setSelectedFile] = useState(null)
  const [justSucceeded, setJustSucceeded] = useState(false)
  const [fileError, setFileError] = useState(null)

  const inputRef = useRef(null)

  const acceptFile = useCallback((file) => {
    if (!file) return

    if (!file.name.toLowerCase().endsWith('.csv')) {
      setFileError('Only CSV files are supported.')
      setSelectedFile(null)
      setJustSucceeded(false)
      return
    }

    setFileError(null)
    setJustSucceeded(false)
    setSelectedFile(file)
  }, [])

  const handleDrop = (e) => {
    e.preventDefault()
    setIsDragging(false)
    acceptFile(e.dataTransfer.files?.[0])
  }

  const handleUpload = async () => {
    if (!selectedFile) return

    try {
      await onUpload(selectedFile)
      setJustSucceeded(true)
      setSelectedFile(null)
      setFileError(null)
    } catch {
      // Error is displayed through the error prop
    }
  }

  return (
    <div>
      <div
        onDragOver={(e) => {
          e.preventDefault()
          setIsDragging(true)
        }}
        onDragLeave={() => setIsDragging(false)}
        onDrop={handleDrop}
        onClick={() => inputRef.current?.click()}
        role="button"
        tabIndex={0}
        onKeyDown={(e) => {
          if (e.key === 'Enter' || e.key === ' ') {
            inputRef.current?.click()
          }
        }}
        className={`cursor-pointer rounded-2xl border-2 border-dashed px-6 py-10 text-center transition-colors ${
          isDragging
            ? 'border-accent bg-accent-soft'
            : 'border-border hover:border-border-soft hover:bg-surface-2/50'
        }`}
      >
        <input
          ref={inputRef}
          type="file"
          accept=".csv"
          className="hidden"
          onChange={(e) => acceptFile(e.target.files?.[0])}
        />

        <div className="mx-auto mb-3 flex h-12 w-12 items-center justify-center rounded-full bg-surface-2 text-accent">
          <UploadCloud size={22} />
        </div>

        <p className="font-medium text-text-primary">
          Drag and drop your CSV file here
        </p>

        <p className="mt-1 text-sm text-text-secondary">
          or click to browse — .csv supported
        </p>
      </div>

      {selectedFile && (
        <div className="mt-4 flex items-center justify-between rounded-xl border border-border bg-surface px-4 py-3">
          <div className="flex min-w-0 items-center gap-3">
            <FileSpreadsheet size={18} className="shrink-0 text-cyan" />

            <span className="truncate text-sm text-text-primary">
              {selectedFile.name}
            </span>
          </div>

          <div className="flex shrink-0 items-center gap-2">
            {!isUploading && (
              <button
                onClick={(e) => {
                  e.stopPropagation()
                  setSelectedFile(null)
                  setFileError(null)
                }}
                className="rounded-lg p-1.5 text-text-secondary hover:bg-surface-2"
                aria-label="Remove file"
              >
                <X size={16} />
              </button>
            )}

            <button
              onClick={(e) => {
                e.stopPropagation()
                handleUpload()
              }}
              disabled={isUploading}
              className="rounded-lg bg-accent px-3.5 py-1.5 text-sm font-semibold text-bg disabled:opacity-60"
            >
              {isUploading ? 'Uploading…' : 'Upload dataset'}
            </button>
          </div>
        </div>
      )}

      {isUploading && (
        <div className="mt-3">
          <Spinner label="Validating and storing your data…" />
        </div>
      )}

      {justSucceeded && !isUploading && (
        <div className="mt-3 flex items-center gap-2 rounded-xl bg-cyan-soft px-4 py-2.5 text-sm text-cyan">
          <CheckCircle2 size={16} />
          Dataset uploaded successfully.
        </div>
      )}

      {fileError && (
        <div className="mt-3 flex items-center gap-2 rounded-xl bg-danger-soft px-4 py-2.5 text-sm text-danger">
          <AlertCircle size={16} />
          {fileError}
        </div>
      )}

      {error && (
        <div className="mt-3 flex items-center gap-2 rounded-xl bg-danger-soft px-4 py-2.5 text-sm text-danger">
          <AlertCircle size={16} />
          {error}
        </div>
      )}
    </div>
  )
}