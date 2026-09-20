import { useState } from 'react'
import { Routes, Route, useLocation, useMatch } from 'react-router-dom'
import Sidebar from './components/layout/Sidebar'
import Topbar from './components/layout/Topbar'
import HomePage from './pages/HomePage'
import DashboardPage from './pages/DashboardPage'
import { DatasetsProvider } from './context/DatasetsContext'

function PageChrome({ children }) {
  const [isSidebarOpen, setIsSidebarOpen] = useState(false)
  const location = useLocation()
  const isDashboard = useMatch('/dashboard/:id')

  const title = isDashboard ? 'Dataset dashboard' : 'Overview'
  const subtitle = isDashboard
    ? 'KPIs, anomalies, and AI insights for this dataset'
    : 'Upload data and browse everything you\u2019ve analyzed so far'

  return (
    <div className="flex h-screen bg-bg">
      <Sidebar isOpen={isSidebarOpen} onClose={() => setIsSidebarOpen(false)} />
      <div className="flex min-w-0 flex-1 flex-col">
        <Topbar
          onMenuClick={() => setIsSidebarOpen(true)}
          title={title}
          subtitle={subtitle}
          key={location.pathname}
        />
        <main className="flex-1 overflow-y-auto">{children}</main>
      </div>
    </div>
  )
}

export default function App() {
  return (
    <DatasetsProvider>
      <PageChrome>
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/dashboard/:datasetId" element={<DashboardPage />} />
        </Routes>
      </PageChrome>
    </DatasetsProvider>
  )
}
