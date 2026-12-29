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
Verified on 28 Dec 2026 with Maven 3.9.9 and Java 25.0.1 (compiled with `--release 21`). Each independent project passed its MockMvc test (1 test, 0 failures), and live POST/list checks returned 201/200 for all three services. Eureka client registration is covered in Lab 09. The workstation already has an nginx listener on port 8081, so Student Service was live-tested on port 8091 using `-Dspring-boot.run.arguments=--server.port=8091`; its configured assignment port remains 8081. Live Student Service output is captured in screenshots/day-08-student-service.png.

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
