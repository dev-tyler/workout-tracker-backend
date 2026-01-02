# Project Structure Plan

This document outlines the architectural patterns and directory structure for the Workout Tracker Backend.

## Architectural Pattern
We will follow a standard **Spring Boot Layered Architecture**:

1.  **Presentation Layer (`controller`)**: Handles HTTP requests and maps them to service calls.
2.  **Business Layer (`service`)**: Contains core logic and transaction management.
3.  **Persistence Layer (`repository`)**: Interfaces with the database using Spring Data JPA.
4.  **Domain Layer (`model`)**: Represents the database entities.

## Directory Structure

```text
src/main/java/com/tyler/workout_tracker_backend/
├── config/             # App configuration (e.g., Security, Swagger/OpenAPI)
├── controller/         # REST Controllers (e.g., WorkoutController)
├── dto/                # Data Transfer Objects (Requests/Responses)
├── exception/          # Global Exception Handling
├── model/              # JPA Entities (Workout, Exercise, Set)
├── repository/         # Spring Data Repositories
└── service/            # Business Logic Services
```

## entity Relationship Diagram (Planned)

- **User**: _(Future)_
- **Workout**: Represents a single workout session.
    - `id`, `startTime`, `endTime`, `notes`
    - One-to-Many -> **Exercise**
- **Exercise**: A specific exercise performed during a workout.
    - `id`, `name` (e.g., "Bench Press")
    - One-to-Many -> **Set**
- **Set**: Details of the performance.
    - `id`, `reps`, `weight`, `rpe`

## Next Immediate Steps
1.  **Database Configuration**: Set up Postgres docker.
2.  **Entity Creation**: Define `Workout`, `Exercise`, `Set` classes.
3.  **Repository Layer**: Create repositories for the entities.
