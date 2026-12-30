# Backend Lab 02: Spring Data JPA

## Objective
Connect a Spring Boot student API to MySQL using Spring Data JPA and derived repository queries.

## Concepts covered
JPA entities, generated IDs, `JpaRepository`, persistence operations, derived query methods, datasource configuration, environment variables, and H2-backed repository tests.

## Requirements
- JDK 21 (the workstation has JDK 25; the project compiles for Java 21)
- Maven 3.9+
- MySQL 8.4, or Docker Desktop with its Linux engine running
- Postman for HTTP checks

## Start MySQL with Docker
Docker Desktop and Docker CLI are installed. The Lab 02 Compose file exposes MySQL at host port 3307 because port 3306 was already occupied. In this folder:

```powershell
Copy-Item .env.example .env
notepad .env
```

Replace both sample values in `.env` with private passwords. Do not commit `.env`. Start the database and wait until it is healthy:

```powershell
docker compose up -d
docker compose ps
```

For an existing MySQL installation, run `sql/studentdb.sql` to create the database. After the API creates the table, run `sql/verify-students.sql` to inspect saved rows. Set connection values in PowerShell before starting the API:

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3307/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
$env:DB_USERNAME = 'studentapp'
$env:DB_PASSWORD = '<the password you set in .env>'
```

The password is supplied through the environment and is not stored in project source. Hibernate creates/updates the `students` table on first startup.

## Run and test

```powershell
mvn test
mvn spring-boot:run
```

The API listens at `http://localhost:8082`. Import `postman/Student-Data-JPA.postman_collection.json` and try list, get-by-ID, create, department filter, exact-name filter, marks filter, and delete. Filter examples:

- `GET /students?department=Computer%20Science`
- `GET /students?name=Asha%20Rao`
- `GET /students?marksGreaterThan=80`

The collection's POST request creates a persistent record; use a unique email for repeated requests. After running the API, execute the SELECT statements in `sql/verify-students.sql` to confirm saved records in MySQL Workbench.

## Expected output
Repository tests use an in-memory H2 database in MySQL compatibility mode. The MySQL-backed API returns stored rows as JSON; IDs depend on prior inserts.

## Verification
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, Spring Boot 3.5.6, and the available MySQL 8.4.13 database.

- `mvn -B verify` completed with `BUILD SUCCESS`; all 4 repository tests passed with 0 failures, errors, or skips. Tests used the configured in-memory H2 database.
- The packaged application connected to the MySQL datasource configured by the local `.env` credentials. Schema validation succeeded, and the application started on port 8083 for this check.
- Live API checks passed: `GET /students` (200), `POST /students` (201), `GET /students/{id}` (200), department filter (200), exact student-name filter (200), and marks-greater-than filter (200). `DELETE /students/{id}` returned 204; a following list confirmed the temporary verification record was gone.
- The original MySQL row remained present after cleanup. The existing screenshot in `screenshots/day-02-mysql-students-api.png` was reviewed and its displayed student matches the live list response.
## Problem Statement

Student records must survive application restarts and support the repository lookup and filter operations in the lab.

## Technologies Used

Java 21 target; Spring Boot; Spring Data JPA; MySQL; Maven; H2 test database.

## Implementation Details

JPA entities, generated IDs, `JpaRepository`, persistence operations, derived query methods, datasource configuration, environment variables, and H2-backed repository tests.

## Project Structure

- .env
- .env.example
- compose.yaml
- pom.xml
- postman/
- sql/
- src/
- src/main/
- src/test/
- src/main/java/
- src/main/resources/
- src/test/java/

## Steps to Execute

Use the existing run/setup sections in this order: [Start MySQL with Docker](#start-mysql-with-docker), [Run and test](#run-and-test). They retain the complete commands, configuration, and port notes.

## Screenshots

[day-02-mysql-students-api.png](screenshots/day-02-mysql-students-api.png)

## Learning Outcomes

JPA entities, generated IDs, `JpaRepository`, persistence operations, derived query methods, datasource configuration, environment variables, and H2-backed repository tests.
