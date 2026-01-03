# 🤖 AI Resume-Job Matcher

An intelligent resume-job matching system that uses AI to analyze resumes against job descriptions, providing detailed match scores and skill gap analysis.

## 🚀 Features

- **Resume Upload**: Support for PDF upload and text input
- **AI-Powered Skill Extraction**: Uses OpenAI API (with fallback to pattern matching)
- **Smart Matching Algorithm**: Calculates compatibility scores between resumes and job descriptions
- **Skill Gap Analysis**: Identifies missing skills and matched competencies
- **Modern UI**: Clean, responsive React frontend
- **Robust Backend**: Spring Boot REST API with H2/MySQL database

## 🛠️ Tech Stack

- **Backend**: Java 17 + Spring Boot 3 + H2/MySQL
- **Frontend**: React 18 + Vite + Axios
- **AI**: OpenAI API (optional) + Pattern matching fallback
- **PDF Processing**: Apache PDFBox

## 🚀 Quick Start

### One-Click Setup (Recommended)

```bash
RUN-APP.bat
```

This automatically starts both backend and frontend with H2 database (no setup required).

### Manual Setup

1. **Start Backend:**

   ```bash
   cd resume-matcher-backend
   .\mvnw.cmd spring-boot:run
   ```

2. **Start Frontend** (new terminal):

   ```bash
   cd resume-matcher-frontend
   npm run dev
   ```

3. **Open Browser:** http://localhost:5173

## 📋 Prerequisites

- **Java 17+** (JDK)
- **Node.js 16+** and npm
- **OpenAI API Key** (optional - has fallback)

## 🎯 How to Use

1. **Upload Resume**: Choose between PDF upload or text paste
2. **Enter Job Details**: Provide job title, company, and description
3. **Analyze Match**: Click "Analyze Match" to process
4. **View Results**: See match score, matched skills, and gaps

## ⚙️ Configuration

### Database Options

**H2 Database (Default - Easy Setup)**

- ✅ No configuration required
- ✅ Works immediately
- ❌ Data lost when app stops
- 🌐 H2 Console: http://localhost:8080/h2-console

**MySQL Database (Production)**
Edit `resume-matcher-backend/src/main/resources/application.properties`:

```properties
# Comment out H2 lines and uncomment MySQL lines
spring.datasource.url=jdbc:mysql://localhost:3306/resume_matcher_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### OpenAI API (Optional)

Set environment variable for enhanced skill extraction:

```bash
set OPENAI_API_KEY=your_api_key_here
```

Without API key, the system uses pattern matching fallback.

## 🔧 API Endpoints

- `POST /api/match` - Analyze resume-job match
- `POST /api/resumes/upload` - Upload PDF resume
- `POST /api/resumes/text` - Submit resume text
- `GET /api/jobs` - List all jobs

## 📁 Project Structure

```
📁 AI Resume-Job Matcher
├── 📄 RUN-APP.bat               # One-click startup (Recommended)
├── 📄 run-backend.bat           # Backend only startup
├── 📄 setup-and-run.bat         # Full setup with MySQL
├── 📄 setup-and-run.sh          # Unix/Linux setup
├── 📄 README.md                 # This file
├── 📄 QUICK-START.md            # Quick start guide
├── 📄 SETUP-GUIDE.md            # Detailed setup guide
├── 📄 .gitignore                # Git ignore rules
├── 📁 .vscode/                  # VS Code settings
├── 📁 resume-matcher-backend/   # Spring Boot backend
│   ├── 📁 src/main/java/com/resumematcher/
│   │   ├── 📁 controller/       # REST controllers
│   │   ├── 📁 service/         # Business logic
│   │   ├── 📁 entity/          # JPA entities
│   │   ├── 📁 repository/      # Data repositories
│   │   ├── 📁 dto/             # Data transfer objects
│   │   └── 📁 config/          # Configuration
│   ├── 📁 src/main/resources/  # Application properties
│   ├── 📄 pom.xml              # Maven dependencies
│   ├── 📄 mvnw.cmd             # Maven wrapper (Windows)
│   └── 📄 mvnw                 # Maven wrapper (Unix)
└── 📁 resume-matcher-frontend/  # React frontend
    ├── 📁 src/
    │   ├── 📁 components/      # UI components
    │   ├── 📁 pages/          # Page components
    │   ├── 📁 api/            # API integration
    │   ├── 📄 App.jsx         # Main app component
    │   └── 📄 main.jsx        # Entry point
    ├── 📄 package.json        # npm dependencies
    ├── 📄 vite.config.js      # Vite configuration
    └── 📄 index.html          # HTML template
```

## 🆘 Troubleshooting

**Backend won't start?**

- Ensure Java 17+ is installed
- Check if port 8080 is free

**Frontend won't start?**

- Ensure Node.js 16+ is installed
- Run `npm install` in resume-matcher-frontend folder

**Can't connect to database?**

- Using H2 (default): Should work automatically
- Using MySQL: Check MySQL is running and credentials are correct

## 📱 Access Points

- **Main App**: http://localhost:5173
- **Backend API**: http://localhost:8080
- **H2 Database Console**: http://localhost:8080/h2-console

---

**Built with ❤️ using Spring Boot and React**
