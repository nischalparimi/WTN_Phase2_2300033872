# Backend Lab 05: Testing and Mocking

## Objective
Test student-service logic with JUnit and Mockito, and exercise REST mappings with MockMvc.

## Concepts covered
JUnit 5, Mockito `@Mock` and `@InjectMocks`, `when(...).thenReturn(...)`, `verify(...)`, exception assertions, and `@WebMvcTest` with MockMvc.

## Requirements
JDK 21 (current workstation JDK 25), Maven 3.9+, and Postman (optional).

## Run tests and API

```powershell
mvn test
mvn spring-boot:run
```

The in-memory API listens at `http://localhost:8085`. Import `postman/Student-Testing.postman_collection.json` for manual endpoint checks.

## Test coverage

- Service unit tests: list, create, retrieve, not-found, and delete behavior with a mocked repository.
- Controller MockMvc tests: list, by-ID, missing ID, POST, and DELETE status/JSON behavior.

## Verification Scope
The recorded Maven test results and live API checks are listed in Verification.
## Verification
Verified on 29 Dec 2026 with JDK 21.0.8, Maven 3.9.9, and Spring Boot 3.5.6. **Status: PASS.**

- `mvn -B verify` completed with `BUILD SUCCESS`; all 10 tests passed (5 service and 5 controller) with 0 failures, errors, or skips. The executable JAR was packaged.
- The in-memory application started on port 8085. `GET /students` returned the two seeded students (200); create returned 201; find by ID returned 200; missing ID returned 404; delete returned 204 and a follow-up GET returned 404.
- The temporary student was deleted after the checks. The application uses an in-memory repository; database connectivity does not apply.
- The existing screenshot in `screenshots/day-05-student-tests-api.png` was reviewed and matches the live seeded list. It was not modified.
- Maven emitted a non-blocking Mockito dynamic-agent warning during tests. No test failures or runtime issues were observed.

## Problem Statement

Service behavior and HTTP endpoints need automated tests that isolate collaborators and check responses.

## Technologies Used

Java 21 target; Spring Boot; Maven; JUnit 5; Mockito; MockMvc.

## Implementation Details

Service unit tests and controller tests use mocks and MockMvc to check the behaviors listed in Test coverage.

## Project Structure

- pom.xml
- src/main/java/
- src/main/resources/
- src/test/java/
- postman/

## Steps to Execute

Use the existing run/setup sections in this order: [Run tests and API](#run-tests-and-api). They retain the complete commands, configuration, and port notes.

## Expected Output

The documented Maven suite exercises service and controller behavior; the listed API requests can be used for manual checks.

## Screenshots

[day-05-student-tests-api.png](screenshots/day-05-student-tests-api.png)

## Learning Outcomes

- Separate unit and web-layer tests
- use Mockito to control dependencies
- assert HTTP status and response data.
