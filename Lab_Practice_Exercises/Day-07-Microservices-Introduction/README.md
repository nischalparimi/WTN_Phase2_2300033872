# Backend Lab 07: Introduction to Microservices

## Objective
Build and inspect a student-management **monolith** with Student, Course, Marks, and Department modules, then identify how those modules could become services.

## Concepts covered
Module boundaries, in-process service dependencies, a shared application/runtime, REST controllers, and the architectural differences between a monolith and microservices.

## Module responsibilities and dependencies

| Module | Responsibility | Depends on |
|---|---|---|
| Student | Registers students and records department/course IDs | Department and Course services |
| Course | Maintains the course catalogue | None |
| Marks | Records subject marks for a student | Student service |
| Department | Maintains department catalogue | None |

The modules are Java packages and Spring beans inside one application. Their demonstration data is in memory and resets at restart.

## Architecture

```mermaid
flowchart LR
    Client[Postman / Client] --> App[One Spring Boot Application]
    subgraph Monolith[Student Management Monolith]
      Student[Student Module]
      Course[Course Module]
      Marks[Marks Module]
      Department[Department Module]
      Student --> Department
      Student --> Course
      Marks --> Student
    end
    App --> Student
    App --> Course
    App --> Marks
    App --> Department
    Student --> DB[(Shared in-memory store)]
    Course --> DB
    Marks --> DB
    Department --> DB
```

The editable Mermaid source is `docs/monolith-architecture.mmd`.

## Monolith versus microservices

| Monolith (this lab) | Microservices (next lab) |
|---|---|
| One deployable process and one application build | Each service has its own deployable application |
| Modules call Spring beans directly | Services communicate over network APIs or messaging |
| One process failure can affect all modules | Services can scale and fail independently, with added network/operations complexity |
| A shared release deploys all modules | Services can be released independently |

## Requirements and run

JDK 21 (current workstation JDK 25), Maven 3.9+, and Postman (optional).

```powershell
mvn test
mvn spring-boot:run
```

The app listens at `http://localhost:8087`. Import `postman/Student-Monolith.postman_collection.json`.

## Expected output
Departments and courses return seeded records. Creating a student with department ID 1 and course IDs 1 and 2 returns 201. The Marks module can then record marks for that student in the same application.

## Verification Scope
Recorded Maven tests and live API results are listed in Verification.
## Verification
Verified on 28 Dec 2026 with Maven 3.9.9 and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 3 module integration tests, 0 failures.
- Live GET requests returned the seeded departments and courses. Registering a student returned 201; the Marks module then recorded a mark for that student with 201.
- A genuine live API screenshot is linked in Screenshots.


Genuine monolith student API screenshot: screenshots/day-07-monolith-students.png.

## Problem Statement

Student, course, and marks responsibilities need to be modeled as modules in a single application before service separation.

## Technologies Used

Java 21 target; Spring Boot; Spring Web; Maven; JUnit/MockMvc.

## Implementation Details

The monolith groups the student, course, and marks responsibilities and documents their module dependencies and comparison with separate services.

## Project Structure

- pom.xml
- src/main/java/
- src/main/resources/
- src/test/java/
- postman/

## Steps to Execute

Use the existing run/setup sections in this order: [Requirements and run](#requirements-and-run). They retain the complete commands, configuration, and port notes.

## Screenshots

[day-07-monolith-students.png](screenshots/day-07-monolith-students.png)

## Learning Outcomes

- Identify service boundaries
- compare a modular monolith with independently deployed services
- trace module dependencies.
