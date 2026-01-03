# 🚀 Quick Start Guide

## Instant Setup (No MySQL Required!)

### One-Click Start (Recommended)

```bash
RUN-APP.bat
```

This will automatically:

- Build the backend
- Start backend with H2 database
- Start frontend
- Open browser to http://localhost:5173

### Manual Steps

1. **Start Backend:**

   ```bash
   cd resume-matcher-backend
   .\mvnw.cmd spring-boot:run
   ```

2. **Start Frontend** (in new terminal):

   ```bash
   cd resume-matcher-frontend
   npm run dev
   ```

3. **Open Browser:** http://localhost:5173

## 🎯 How to Use

1. **Upload Resume**: Paste your resume text or upload PDF
2. **Enter Job Details**: Job title, company, and job description
3. **Click "Analyze Match"**: Get AI-powered match analysis
4. **View Results**: See match score, matched skills, and missing skills

## 🔧 Database Options

### H2 Database (Default - Easy Setup)

- ✅ No configuration required
- ✅ Works immediately
- ❌ Data lost when app stops
- 🌐 H2 Console: http://localhost:8080/h2-console

### MySQL Database (Production)

Edit `resume-matcher-backend/src/main/resources/application.properties`:

```properties
# Comment out H2 lines and uncomment MySQL lines
spring.datasource.url=jdbc:mysql://localhost:3306/resume_matcher_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## 🆘 Troubleshooting

**Backend won't start?**

- Ensure Java 17+ is installed
- Check if port 8080 is free

**Frontend won't start?**

- Ensure Node.js 16+ is installed
- Run `npm install` in resume-matcher-frontend folder

## 📱 Access Points

- **Main App**: http://localhost:5173
- **Backend API**: http://localhost:8080
- **H2 Database Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: `password`

---

**Ready to match resumes? Run `RUN-APP.bat` and start analyzing! 🎯**
