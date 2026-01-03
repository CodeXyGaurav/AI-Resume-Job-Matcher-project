# 🛠️ AI Resume-Job Matcher Setup Guide

This guide will help you set up and run the AI Resume-Job Matcher application on your local machine.

## 📋 System Requirements

### Prerequisites

- **Java Development Kit (JDK) 17+**
- **Node.js 16+** with npm
- **Git** (for cloning the repository)

### Optional

- **MySQL 8.0+** (for production use)
- **OpenAI API Key** (for enhanced skill extraction)

## 🚀 Quick Setup

### Option 1: One-Click Start (Recommended)

```bash
RUN-APP.bat
```

### Option 2: Manual Setup

1. **Start Backend:**

   ```bash
   cd resume-matcher-backend
   .\mvnw.cmd spring-boot:run
   ```

2. **Start Frontend:**
   ```bash
   cd resume-matcher-frontend
   npm run dev
   ```

## 🔧 Installation Steps

### Step 1: Install Java JDK 17+

#### Windows

1. Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)
2. Run the installer and follow the setup wizard
3. Verify installation:
   ```cmd
   java -version
   ```

#### macOS

```bash
# Using Homebrew
brew install openjdk@17
```

#### Linux (Ubuntu/Debian)

```bash
sudo apt update
sudo apt install openjdk-17-jdk
java -version
```

### Step 2: Install Node.js and npm

#### Windows

1. Download from [nodejs.org](https://nodejs.org/)
2. Run the installer (includes npm)
3. Verify installation:
   ```cmd
   node --version
   npm --version
   ```

#### macOS

```bash
# Using Homebrew
brew install node
```

#### Linux (Ubuntu/Debian)

```bash
# Using NodeSource repository
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt-get install -y nodejs
```

### Step 3: Clone and Setup Project

```bash
git clone <repository-url>
cd ai-resume-job-matcher
```

## ⚙️ Configuration

### Database Configuration

**H2 Database (Default - No Setup Required)**

- Works out of the box
- Data stored in memory
- Perfect for development and testing

**MySQL Database (Production)**

1. Install MySQL and create database:

   ```sql
   CREATE DATABASE resume_matcher_db;
   ```

2. Edit `resume-matcher-backend/src/main/resources/application.properties`:
   ```properties
   # Comment out H2 lines and uncomment MySQL lines
   spring.datasource.url=jdbc:mysql://localhost:3306/resume_matcher_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### OpenAI API Configuration (Optional)

For enhanced skill extraction:

1. Get API key from [OpenAI Platform](https://platform.openai.com/api-keys)
2. Set environment variable:
   ```bash
   set OPENAI_API_KEY=your_api_key_here
   ```

**Note:** The application works without OpenAI API using pattern matching fallback.

## 🧪 Testing the Setup

1. **Backend Health Check:**

   ```bash
   curl http://localhost:8080/api/jobs
   ```

2. **Frontend Access:**

   - Navigate to http://localhost:5173

3. **End-to-End Test:**
   - Upload a resume
   - Enter job details
   - Verify match results display

## 🔍 Troubleshooting

### Java Issues

**Error: JAVA_HOME not set**

```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%
```

### Port Issues

**Error: Port 8080 already in use**

```bash
# Windows - Find and kill process
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Build Issues

**Error: Maven build failed**

```bash
cd resume-matcher-backend
.\mvnw.cmd clean install -DskipTests
```

**Error: npm install failed**

```bash
cd resume-matcher-frontend
npm cache clean --force
npm install
```

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [React Documentation](https://reactjs.org/docs)
- [Vite Documentation](https://vitejs.dev/guide/)

---

**Happy coding! 🚀**
