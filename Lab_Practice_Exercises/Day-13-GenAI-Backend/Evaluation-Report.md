# Lab 13 GenAI Evaluation Report

## 1. Generated Student REST API test cases

The attached collection targets Lab 01's `StudentController` and checks list, get, not-found, create, invalid request, update, and delete behavior.

| Case | Expected result | Source evidence |
| --- | --- | --- |
| List students | 200 and JSON array | `StudentControllerTest.listsStudents` |
| Get ID 1 | 200 with matching ID | Controller lookup path; live API check recorded in Lab 01 README |
| Get unknown ID | 404 | `StudentControllerTest.returnsNotFoundForUnknownStudent` |
| Create valid student | 201 with generated ID | `StudentControllerTest.createsStudentAndValidatesRequest` |
| Create invalid fields | 400 | Same test: blank name, invalid email, marks above 100 |
| Update existing ID | 200 with changed name | `StudentControllerTest.updatesExistingStudent` |
| Delete existing ID | 204 | `StudentControllerTest.deletesExistingStudent` |

Verified by re-running Lab 01's Maven test suite on 28 Dec 2026: BUILD SUCCESS. The collection is ready for Postman; set its `baseUrl` to a free port (default here is 8090) before starting Lab 01 because the workstation's 8081 port is occupied.

## 2. Spring Boot exceptions and handling

Lab 04 centralizes API error translation in `GlobalExceptionHandler`, annotated with `@RestControllerAdvice`:

- `StudentNotFoundException`: the requested ID is absent; mapped to HTTP 404 Not Found.
- `DuplicateStudentException`: an email already belongs to a student; mapped to HTTP 409 Conflict.
- `InvalidMarksException`: marks fall outside 0–100; mapped to HTTP 400 Bad Request.
- `MethodArgumentNotValidException`: request bean validation fails (blank name, malformed email, or out-of-range marks); mapped to HTTP 400 Bad Request.

The handler returns one `ApiError` shape with timestamp, status, reason, message, and request path. This keeps controller methods focused on success paths and gives clients consistent failures. Re-ran Lab 04 Maven tests on 28 Dec 2026: BUILD SUCCESS.

## 3. SQL generation and verification

`sql/generated-student-queries.sql` contains generated queries for reading rows, grouping by department, selecting marks above 80, and looking up the unique email. The queries use columns in Lab 02's `students` entity/table. Ran the existing `sql/verify-students.sql` against the running MySQL 8.4 container and confirmed the table exists and the generated read/filter fields are valid. The live row was `Nila Sen | Computer Science | nila.sen@example.com | 93`; the marks-above-80 query returned that row.

## 4. Student service code review

Reviewed Lab 01's `StudentService`, Lab 02's `StudentRepository`, and Lab 04's `StudentService`:

- Lab 01 uses `ConcurrentHashMap` for in-memory storage and `AtomicLong` for IDs. Sorting the list by ID gives stable response order. The map is appropriate for this introductory in-memory exercise; process restart clears its data.
- Lab 02's `JpaRepository` derives department, exact-name, partial case-insensitive name, and marks filters from method names. JPA owns persistence; the methods do not need handwritten SQL.
- Lab 04 validates marks before insert and checks duplicate email case-insensitively. For a database-backed multi-request service, the unique email rule should also be enforced by a database unique constraint so concurrent requests cannot both pass the in-memory check.
- Across the exercises, controller tests cover status codes and payloads. Production hardening could add pagination to unbounded list endpoints and avoid returning mutable entity objects directly.

## 5. Conclusion

The generated API cases align with controller tests, the exception descriptions match the actual `@RestControllerAdvice` mappings, and the generated SQL ran against the Lab 02 MySQL schema. No generated code was treated as correct without checking it against the repository and database.
