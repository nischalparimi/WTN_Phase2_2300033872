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

## Verification
Test and live-server results will be recorded after execution. No screenshots are claimed before a real run.
## Verification
Verified on 28 Dec 2026 with Maven 3.9.9 and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 10 JUnit/Mockito/MockMvc tests, 0 failures.
- Live API checks: GET list 200, POST 201, and missing student 404.
- Screenshots remain pending genuine Postman captures. None have been fabricated.


Genuine live API response: [screenshots/day-05-student-tests-api.png](screenshots/day-05-student-tests-api.png).
