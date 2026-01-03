#!/bin/bash

echo "========================================"
echo "AI Resume-Job Matcher Setup (Unix/Linux/Mac)"
echo "========================================"

echo ""
echo "Checking prerequisites..."

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 17 or higher"
    exit 1
fi

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "ERROR: Node.js is not installed or not in PATH"
    echo "Please install Node.js 16 or higher"
    exit 1
fi

# Check if MySQL is running
echo "Checking MySQL connection..."
if ! mysql -u root -ppassword -e "SELECT 1;" &> /dev/null; then
    echo "WARNING: Cannot connect to MySQL with default credentials"
    echo "Please ensure MySQL is running and update credentials in application.properties"
    echo "Default expected: username=root, password=password, database=resume_matcher_db"
    echo ""
fi

echo "Prerequisites check completed!"
echo ""

# Setup Backend
echo "========================================"
echo "Setting up Backend..."
echo "========================================"
cd resume-matcher-backend

echo "Installing backend dependencies..."
./mvnw clean install -DskipTests
if [ $? -ne 0 ]; then
    echo "ERROR: Backend setup failed"
    exit 1
fi

echo "Starting backend server..."
./mvnw spring-boot:run &
BACKEND_PID=$!

cd ..

# Setup Frontend
echo "========================================"
echo "Setting up Frontend..."
echo "========================================"
cd resume-matcher-frontend

echo "Installing frontend dependencies..."
npm install
if [ $? -ne 0 ]; then
    echo "ERROR: Frontend setup failed"
    kill $BACKEND_PID 2>/dev/null
    exit 1
fi

echo "Starting frontend development server..."
npm run dev &
FRONTEND_PID=$!

cd ..

echo ""
echo "========================================"
echo "Setup Complete!"
echo "========================================"
echo ""
echo "Backend: http://localhost:8080"
echo "Frontend: http://localhost:5173"
echo ""
echo "The application should be accessible at http://localhost:5173"
echo ""
echo "To stop the servers, press Ctrl+C"
echo ""

# Wait for user interrupt
trap "echo 'Stopping servers...'; kill $BACKEND_PID $FRONTEND_PID 2>/dev/null; exit 0" INT
wait