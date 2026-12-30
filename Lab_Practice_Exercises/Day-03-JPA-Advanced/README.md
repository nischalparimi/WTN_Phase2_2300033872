# Backend Lab 03: Advanced JPA Operations

## Objective
Extend the student data model with pagination, sorting, filtering, a custom JPQL query, and the requested JPA relationship types.

## Concepts covered
`Pageable`, `Page`, `Sort`, derived nested-property queries, JPQL `@Query`, `@OneToOne`, `@OneToMany`, `@ManyToOne`, and `@ManyToMany`.

## Relationships

- Student to Address: one-to-one, owned by Student with a unique address foreign key.
- Department to Students: one-to-many and many-to-one.
- Students to Courses: many-to-many through `student_courses`.

## Requirements and setup
JDK 21, Maven, and MySQL 8.4 or Docker Desktop. The Lab 02 MySQL container maps to host port 3307. Run `sql/studentadvanced.sql` once, then set connection variables:

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3307/studentadvanced?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
$env:DB_USERNAME = 'studentapp'
$env:DB_PASSWORD = '<the local password configured for Lab 02>'
```

## Run

```powershell
mvn test
mvn spring-boot:run
```

The app listens at `http://localhost:8083`. Import `postman/Advanced-JPA.postman_collection.json`.

## API examples

- `GET /students?page=0&size=5&sortBy=studentName&direction=asc`
- `GET /students?department=Computer%20Science&page=0&size=10&sortBy=marks&direction=desc`
- `GET /students/sorted?by=marks&direction=desc`
- `GET /students/high-scorers?minimumMarks=80` (custom JPQL)
- `POST /students` with student fields, `departmentName`, address fields, and a `courses` array. The registration service creates or reuses the department and courses, then saves the relationships.

After a POST, run `sql/verify-students.sql` to inspect department, address, and student-course joins.

## Verification status
Maven tests and MySQL-backed API checks are recorded in Verification. The live API screenshot is linked in Screenshots.
## Verification
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, Spring Boot 3.5.6, and MySQL 8.4.13.

- `mvn -B verify` completed with `BUILD SUCCESS`; all 4 repository tests passed with 0 failures, errors, or skips. Tests used the configured in-memory H2 database.
- The packaged application connected to the `studentadvanced` MySQL database with schema validation enabled and started on port 8083.
- A temporary registration returned 201 and returned the generated student with its department, address, and two courses. Find by ID returned 200 with those relationships.
- Pagination returned 200 with the expected page metadata. Department filtering returned the temporary student; sorting by marks descending returned records in descending order; the JPQL high-scorer query returned the expected qualifying student. An invalid registration returned 400.
- The temporary student and its address, department, course links, and newly created courses were removed after testing. The original two database records remained.
- The existing screenshot in `screenshots/day-03-advanced-jpa.png` was reviewed; its paginated response and related student data match the live API output.

## Problem Statement

The student model needs related entities and query behavior for pagination, sorting, and JPQL/repository lookups.

## Technologies Used

Java 21 target; Spring Boot; Spring Data JPA; MySQL; Maven; H2 for tests.

## Implementation Details

Student relationships, pagination, sorting, and repository queries are demonstrated by the entities, repositories, and API examples in this project.

## Project Structure

- pom.xml
- src/main/java/
- src/main/resources/
- src/test/java/
- postman/

## Steps to Execute

Use the existing run/setup sections in this order: [Run](#run). They retain the complete commands, configuration, and port notes.

## Expected Output

The documented API examples return related student data and paged or sorted results with pagination metadata.

## Screenshots

[day-03-advanced-jpa.png](screenshots/day-03-advanced-jpa.png)

## Learning Outcomes

- Model entity relationships
- choose fetch behavior carefully
- apply pagination and sorting
- write repository queries.
