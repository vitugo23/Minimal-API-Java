# ☕ Java minimal API

A full-stack customer management system built with Java, Maven with Minimal API, following clean architecture principles with separate layers for API, Data, Models, and comprehensive testing.

# What is included

## Spring Boot backend (package `com.api.demo`) with:

  - BCrypt password hashing
  - JWT auth reading secret from environment variable `JWT_SECRET`
  - DTOs, services, controllers
  - Global exception handler
  - CORS configuration
  - Example unit test (AuthControllerTest)
  - Dockerfile

## React frontend (create-react-app style) with:
  - Task UI, Register/Login demo buttons
  - Dockerfile serving build via nginx
  - nginx conf (optional)

## docker-compose.yml to build both services

## How to run locally (without Docker)
### Backend
cd backend
mvn clean package

### Frontend
cd frontend
npm install
npm start

## How to build & run with Docker Compose (recommended)
Make sure Docker & Docker Compose are installed locally.

# Build and run
docker compose up --build

# The frontend will be at http://localhost:3000 and backend at http://localhost:8080

## How to build Docker images and export them to tar files (if you want to ship images)
# Build images
docker build -t demo-backend:latest ./backend
docker build -t demo-frontend:latest ./frontend

# Save images to tar
docker save demo-backend:latest -o demo-backend.tar
docker save demo-frontend:latest -o demo-frontend.tar

# Load images on another machine
docker load -i demo-backend.tar
docker load -i demo-frontend.tar
