import { useState } from 'react'
import { Navigate, Route, BrowserRouter as Router, Routes } from 'react-router-dom'
import MatchResult from './pages/MatchResult'
import UploadResume from './pages/UploadResume'

function App() {
  const [matchResult, setMatchResult] = useState(null)

  return (
    <Router>
      <div style={{ minHeight: '100vh', backgroundColor: '#f5f5f5' }}>
        <header style={{
          backgroundColor: '#2563eb',
          color: 'white',
          padding: '1rem 0',
          boxShadow: '0 2px 4px rgba(0,0,0,0.1)'
        }}>
          <div style={{
            maxWidth: '1200px',
            margin: '0 auto',
            padding: '0 1rem'
          }}>
            <h1 style={{ margin: 0, fontSize: '1.5rem' }}>
              🤖 AI Resume-Job Matcher
            </h1>
          </div>
        </header>

        <main style={{
          maxWidth: '1200px',
          margin: '0 auto',
          padding: '2rem 1rem'
        }}>
          <Routes>
            <Route 
              path="/" 
              element={<UploadResume onMatchResult={setMatchResult} />} 
            />
            <Route 
              path="/result" 
              element={
                matchResult ? 
                <MatchResult result={matchResult} onNewMatch={() => setMatchResult(null)} /> : 
                <Navigate to="/" replace />
              } 
            />
          </Routes>
        </main>
      </div>
    </Router>
  )
}

export default App