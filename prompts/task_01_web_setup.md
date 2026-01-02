# Task 01: Initial Web Layer Setup

## Goal
Enable the application to handle HTTP requests by adding the necessary dependencies and creating a simple verification endpoint.

## Prerequisite Check
- [x] Check `build.gradle` for existing dependencies (Currently only has core starter).

## Steps

### 1. Add Web Dependencies
Modify `build.gradle` to include:
- `implementation 'org.springframework.boot:spring-boot-starter-web'`

### 2. Create Health Check Controller
Create a new controller to verify the API is running.
- **Location**: `src/main/java/com/tyler/workout_tracker_backend/controller/HealthController.java`
- **Endpoint**: `GET /api/health`
- **Response**: `{"status": "UP"}` or similar simple string.

### 3. Verify
- Run the application.
- Curl or browse to `http://localhost:8080/api/health`.

## Next Steps (Preview)
- Configure Database (H2/Postgres).
- Create `Workout` entity.
