import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { matchResumeToJob } from '../api/api'
import ResumeForm from '../components/ResumeForm'

function UploadResume({ onMatchResult }) {
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')
  const navigate = useNavigate()

  const handleSubmit = async (formData) => {
    setLoading(true)
    setError('')

    try {
      const result = await matchResumeToJob(formData)
      onMatchResult(result)
      navigate('/result')
    } catch (err) {
      setError('Failed to process resume. Please try again.')
      console.error('Error:', err)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div>
      <div style={{
        backgroundColor: 'white',
        borderRadius: '8px',
        padding: '2rem',
        boxShadow: '0 2px 10px rgba(0,0,0,0.1)',
        marginBottom: '2rem'
      }}>
        <h2 style={{ 
          marginTop: 0, 
          color: '#1f2937',
          fontSize: '1.5rem',
          marginBottom: '0.5rem'
        }}>
          Upload Your Resume & Job Description
        </h2>
        <p style={{ 
          color: '#6b7280', 
          marginBottom: '2rem',
          lineHeight: '1.5'
        }}>
          Upload your resume and paste the job description to get an AI-powered match analysis
        </p>

        {error && (
          <div style={{
            backgroundColor: '#fee2e2',
            border: '1px solid #fecaca',
            color: '#dc2626',
            padding: '0.75rem',
            borderRadius: '6px',
            marginBottom: '1rem'
          }}>
            {error}
          </div>
        )}

        <ResumeForm onSubmit={handleSubmit} loading={loading} />
      </div>

      <div style={{
        backgroundColor: 'white',
        borderRadius: '8px',
        padding: '1.5rem',
        boxShadow: '0 2px 10px rgba(0,0,0,0.1)'
      }}>
        <h3 style={{ 
          marginTop: 0, 
          color: '#1f2937',
          fontSize: '1.125rem',
          marginBottom: '1rem'
        }}>
          How it works:
        </h3>
        <ol style={{ 
          color: '#6b7280', 
          lineHeight: '1.6',
          paddingLeft: '1.5rem'
        }}>
          <li>Upload your resume (PDF) or paste resume text</li>
          <li>Enter job title, company, and job description</li>
          <li>Our AI extracts skills from both documents</li>
          <li>Get a detailed match score and missing skills analysis</li>
        </ol>
      </div>
    </div>
  )
}

export default UploadResume