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
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, and Spring Boot 3.5.6. **Status: PASS.**

- `mvn -B verify` completed with `BUILD SUCCESS`; all 3 module integration tests passed with 0 failures, errors, or skips. The executable JAR was packaged.
- The single Spring Boot monolith started on port 8087. GET requests to departments, courses, students, and marks returned 200. Temporary department and course creation returned 200; student registration returned 201 with department and course IDs; recording marks through the Marks module returned 201.
- The student list and marks list returned the created records. Registration with an unknown department or course returned 404; recording marks outside 0–100 returned 400; recording marks for an unknown student returned 404.
- Modules use in-memory stores; database connectivity does not apply. Stopping the application cleared the temporary test records and restored seeded data on next startup.
- The existing screenshot in `screenshots/day-07-monolith-students.png` was reviewed. It shows the empty initial student list, matching the live application before temporary registration. It was not modified.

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
