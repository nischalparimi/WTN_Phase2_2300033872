# Backend Lab 13: GenAI Backend Evaluation

## Objective

Use GenAI to draft REST API tests, explain the project's Spring Boot exceptions, generate SQL queries, and review service code. Check each result against the existing exercises and a live database.

## Concepts covered

- Turning an API contract into positive and negative test cases.
- Mapping domain and validation exceptions to HTTP status codes.
- Generating SELECT, GROUP BY, filter, and lookup SQL.
- Reviewing persistence, validation, concurrency, and API design.
- Verifying generated results against tests and MySQL rather than accepting them without checks.

## Requirements

- JDK 21 or newer and Maven 3.9+.
- MySQL 8.4 through the Lab 02 Docker Compose project.
- Postman for the generated REST collection.

## Run the evaluation

1. Run `mvn test` from Lab 01 and Lab 04 to verify the generated REST cases and exception mappings.
2. Start MySQL and Lab 02 as described in the Lab 02 README.
3. Run `sql/generated-student-queries.sql` in MySQL Workbench or the MySQL CLI.
4. Import `postman/Generated-REST-Test-Cases.postman_collection.json`; set `baseUrl` to a free port such as 8090 and run requests in order.
5. Read `Evaluation-Report.md` for the reviewed outputs and code findings.

## Expected output

The REST collection expects 200, 404, 201, 400, 200, and 204 responses for the cases it covers. SQL returns the current students, department counts, students above 80 marks, and the selected email record. The report explains each Lab 04 exception mapping and records code review findings.

## Verification

Verified on 28 Dec 2026. Lab 01 and Lab 04 Maven tests passed. The Lab 02 verification SQL ran against the MySQL 8.4.13 container: `students` existed, the row for Nila Sen was returned, and the marks-above-80 filter returned her 93-mark record. The complete evaluation and query outputs are documented in `Evaluation-Report.md`.

## Screenshot evidence

[Captured Maven test output](screenshots/day-13-maven-test-results.png) is included with the verification log in screenshots/day-13-maven-verification.txt.
