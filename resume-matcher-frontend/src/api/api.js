import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

export const matchResumeToJob = async (formData) => {
  try {
    const response = await api.post('/match', {
      fileName: formData.fileName || 'resume.txt',
      content: formData.content,
      jobTitle: formData.jobTitle,
      company: formData.company,
      jobDescription: formData.jobDescription
    })
    return response.data
  } catch (error) {
    console.error('API Error:', error)
    throw error
  }
}

export const uploadResumeFile = async (file) => {
  try {
    const formData = new FormData()
    formData.append('file', file)
    
    const response = await api.post('/resumes/upload', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    })
    return response.data
  } catch (error) {
    console.error('File Upload Error:', error)
    throw error
  }
}

export const uploadResumeText = async (fileName, content) => {
  try {
    const response = await api.post('/resumes/text', {
      fileName,
      content
    })
    return response.data
  } catch (error) {
    console.error('Text Upload Error:', error)
    throw error
  }
}

export const getJobs = async () => {
  try {
    const response = await api.get('/jobs')
    return response.data
  } catch (error) {
    console.error('Get Jobs Error:', error)
    throw error
  }
}

export default api