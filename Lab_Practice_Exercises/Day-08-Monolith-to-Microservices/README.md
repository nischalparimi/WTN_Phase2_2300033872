# Backend Lab 08: Monolith to Microservices

## Objective
Split the Lab 07 modules into three separately runnable Spring Boot applications: Student (8081), Course (8082), and Marks (8083).

## Independent projects and data

- `student-service/` owns the Student entity, repository, API, Maven build, and H2 file at `data/student_service`.
- `course-service/` owns the Course entity, repository, API, Maven build, and H2 file at `data/course_service`.
- `marks-service/` owns the marks entity, repository, API, Maven build, and H2 file at `data/marks_service`.

Each project has its own POM and H2 database. Each service stores related IDs without calling the other services. Lab 09 adds Eureka client registration; the services can start without the registry, but service discovery requires the Eureka server. H2 data files are ignored by Git.

## Run and test independently

JDK 21 (the workstation has JDK 25), Maven 3.9+, and available ports 8081–8083. Start the Lab 09 Eureka server first when you want the services registered. Open three VS Code terminals, change into each service folder, and run:

```powershell
mvn test
mvn spring-boot:run
```

Each service README lists its endpoints. Stop each app with Ctrl+C. Import the separate collections under `postman/`.

## API checks

- Student: CRUD `/students` and `/students/{id}` on port 8081.
- Course: CRUD `/courses` and `/courses/{id}` on port 8082.
- Marks: CRUD `/marks` and `/marks/{id}` on port 8083.

## Verification
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, Spring Boot 3.5.15, and Spring Cloud 2025.0.3. **Status: PASS.**

- `mvn -B verify` succeeded for all three apps: Student Service 2 tests, Course Service 1 test, and Marks Service 1 test. All 4 passed with 0 failures, errors, or skips; each executable JAR was packaged. Tests used isolated in-memory H2 databases.
- Each existing file-backed H2 database opened successfully with Hibernate schema validation, so the stored schema was checked without applying schema updates. Temporary CRUD records were removed and the original row counts were restored: Student 1, Course 3, Marks 2.
- Live CRUD checks passed for Course Service on port 8082, Student Service on port 8091, and Marks Service on port 8083. Student port 8091 was used because port 8081 was occupied. Create, find, update, delete, missing-ID responses, and post-cleanup counts matched expectations.
- Student Service Feign lookup returned the existing Course Service record using a process-only SimpleDiscoveryClient mapping. No Eureka server was available; Eureka registration is covered by Lab 09 and was not claimed as verified here.
- The three existing screenshots were reviewed and match the persisted service data. No screenshot was modified. Maven emitted non-blocking Mockito dynamic-agent and Spring Cloud LoadBalancer cache warnings.

## Problem Statement

The student, course, and marks responsibilities need separate runnable Spring applications with clear ownership.

## Technologies Used

Java 21 target; Spring Boot; Spring Web; Maven; JUnit/MockMvc where present.

## Implementation Details

- `student-service/` owns the Student entity, repository, API, Maven build, and H2 file at `data/student_service`.
- `course-service/` owns the Course entity, repository, API, Maven build, and H2 file at `data/course_service`.
- `marks-service/` owns the marks entity, repository, API, Maven build, and H2 file at `data/marks_service`.

Each project has its own POM and H2 database. Each service stores related IDs without calling the other services. Lab 09 adds Eureka client registration; the services can start without the registry, but service discovery requires the Eureka server. H2 data files are ignored by Git.

## Project Structure

- course-service/
- course-service/pom.xml
- course-service/src/main/
- course-service/src/test/
- course-service/data/
- course-service/postman/
- marks-service/
- marks-service/pom.xml
- marks-service/src/main/
- marks-service/src/test/
- marks-service/data/
- marks-service/postman/
- postman/
- student-service/
- student-service/pom.xml
- student-service/src/main/
- student-service/src/test/
- student-service/data/
- student-service/postman/

## Steps to Execute

Use the existing run/setup sections in this order: [Run and test independently](#run-and-test-independently). They retain the complete commands, configuration, and port notes.

## Expected Output

Each independent service returns its documented list/create responses when started on its configured port.

## Screenshots

[day-08-course-service.png](screenshots/day-08-course-service.png)
[day-08-marks-service.png](screenshots/day-08-marks-service.png)
[day-08-student-service.png](screenshots/day-08-student-service.png)

## Learning Outcomes

After completing this lab, the learner can explain and apply the behavior described by the objective and implementation sections.
