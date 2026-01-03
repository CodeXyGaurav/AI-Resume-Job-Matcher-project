import { useNavigate } from 'react-router-dom'

function MatchResult({ result, onNewMatch }) {
  const navigate = useNavigate()

  const handleNewMatch = () => {
    onNewMatch()
    navigate('/')
  }

  const getScoreColor = (score) => {
    if (score >= 80) return '#10b981'
    if (score >= 60) return '#f59e0b'
    return '#ef4444'
  }

  const getScoreLabel = (score) => {
    if (score >= 80) return 'Excellent Match'
    if (score >= 60) return 'Good Match'
    if (score >= 40) return 'Fair Match'
    return 'Poor Match'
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
        <div style={{
          display: 'flex',
          justifyContent: 'space-between',
          alignItems: 'center',
          marginBottom: '2rem'
        }}>
          <h2 style={{ 
            margin: 0, 
            color: '#1f2937',
            fontSize: '1.5rem'
          }}>
            Match Analysis Results
          </h2>
          <button
            onClick={handleNewMatch}
            style={{
              backgroundColor: '#2563eb',
              color: 'white',
              border: 'none',
              padding: '0.5rem 1rem',
              borderRadius: '6px',
              cursor: 'pointer',
              fontSize: '0.875rem'
            }}
          >
            New Match
          </button>
        </div>

        <div style={{
          display: 'grid',
          gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))',
          gap: '1rem',
          marginBottom: '2rem'
        }}>
          <div style={{
            backgroundColor: '#f8fafc',
            padding: '1.5rem',
            borderRadius: '8px',
            textAlign: 'center'
          }}>
            <div style={{
              fontSize: '2.5rem',
              fontWeight: 'bold',
              color: getScoreColor(result.matchScore),
              marginBottom: '0.5rem'
            }}>
              {Math.round(result.matchScore)}%
            </div>
            <div style={{
              color: '#6b7280',
              fontSize: '0.875rem',
              marginBottom: '0.25rem'
            }}>
              Match Score
            </div>
            <div style={{
              color: getScoreColor(result.matchScore),
              fontSize: '0.875rem',
              fontWeight: '500'
            }}>
              {getScoreLabel(result.matchScore)}
            </div>
          </div>

          <div style={{
            backgroundColor: '#f8fafc',
            padding: '1.5rem',
            borderRadius: '8px'
          }}>
            <h3 style={{ 
              margin: '0 0 1rem 0', 
              color: '#1f2937',
              fontSize: '1rem'
            }}>
              Job Details
            </h3>
            <div style={{ color: '#6b7280', fontSize: '0.875rem' }}>
              <div><strong>Position:</strong> {result.jobTitle}</div>
              <div><strong>Company:</strong> {result.company}</div>
            </div>
          </div>
        </div>
      </div>

      <div style={{
        display: 'grid',
        gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))',
        gap: '1.5rem'
      }}>
        <div style={{
          backgroundColor: 'white',
          borderRadius: '8px',
          padding: '1.5rem',
          boxShadow: '0 2px 10px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ 
            margin: '0 0 1rem 0', 
            color: '#10b981',
            fontSize: '1.125rem'
          }}>
            ✅ Matched Skills ({result.matchedSkills.length})
          </h3>
          <div style={{
            display: 'flex',
            flexWrap: 'wrap',
            gap: '0.5rem'
          }}>
            {result.matchedSkills.map((skill, index) => (
              <span
                key={index}
                style={{
                  backgroundColor: '#d1fae5',
                  color: '#065f46',
                  padding: '0.25rem 0.75rem',
                  borderRadius: '9999px',
                  fontSize: '0.875rem',
                  border: '1px solid #a7f3d0'
                }}
              >
                {skill}
              </span>
            ))}
          </div>
          {result.matchedSkills.length === 0 && (
            <p style={{ color: '#6b7280', fontStyle: 'italic' }}>
              No matching skills found
            </p>
          )}
        </div>

        <div style={{
          backgroundColor: 'white',
          borderRadius: '8px',
          padding: '1.5rem',
          boxShadow: '0 2px 10px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ 
            margin: '0 0 1rem 0', 
            color: '#ef4444',
            fontSize: '1.125rem'
          }}>
            ❌ Missing Skills ({result.missingSkills.length})
          </h3>
          <div style={{
            display: 'flex',
            flexWrap: 'wrap',
            gap: '0.5rem'
          }}>
            {result.missingSkills.map((skill, index) => (
              <span
                key={index}
                style={{
                  backgroundColor: '#fee2e2',
                  color: '#991b1b',
                  padding: '0.25rem 0.75rem',
                  borderRadius: '9999px',
                  fontSize: '0.875rem',
                  border: '1px solid #fecaca'
                }}
              >
                {skill}
              </span>
            ))}
          </div>
          {result.missingSkills.length === 0 && (
            <p style={{ color: '#6b7280', fontStyle: 'italic' }}>
              No missing skills - perfect match!
            </p>
          )}
        </div>

        <div style={{
          backgroundColor: 'white',
          borderRadius: '8px',
          padding: '1.5rem',
          boxShadow: '0 2px 10px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ 
            margin: '0 0 1rem 0', 
            color: '#2563eb',
            fontSize: '1.125rem'
          }}>
            📄 Your Resume Skills ({result.resumeSkills.length})
          </h3>
          <div style={{
            display: 'flex',
            flexWrap: 'wrap',
            gap: '0.5rem'
          }}>
            {result.resumeSkills.map((skill, index) => (
              <span
                key={index}
                style={{
                  backgroundColor: '#dbeafe',
                  color: '#1e40af',
                  padding: '0.25rem 0.75rem',
                  borderRadius: '9999px',
                  fontSize: '0.875rem',
                  border: '1px solid #bfdbfe'
                }}
              >
                {skill}
              </span>
            ))}
          </div>
        </div>

        <div style={{
          backgroundColor: 'white',
          borderRadius: '8px',
          padding: '1.5rem',
          boxShadow: '0 2px 10px rgba(0,0,0,0.1)'
        }}>
          <h3 style={{ 
            margin: '0 0 1rem 0', 
            color: '#7c3aed',
            fontSize: '1.125rem'
          }}>
            🎯 Job Requirements ({result.jobRequiredSkills.length})
          </h3>
          <div style={{
            display: 'flex',
            flexWrap: 'wrap',
            gap: '0.5rem'
          }}>
            {result.jobRequiredSkills.map((skill, index) => (
              <span
                key={index}
                style={{
                  backgroundColor: '#ede9fe',
                  color: '#5b21b6',
                  padding: '0.25rem 0.75rem',
                  borderRadius: '9999px',
                  fontSize: '0.875rem',
                  border: '1px solid #c4b5fd'
                }}
              >
                {skill}
              </span>
            ))}
          </div>
        </div>
      </div>
    </div>
  )
}

export default MatchResult