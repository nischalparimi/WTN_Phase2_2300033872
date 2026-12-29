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
Source and test cases are prepared. Build/test and MySQL execution results will be recorded after Maven runs. No screenshots are claimed before an actual API and database run.
## Verification
Verified on 28 Dec 2026 with Maven 3.9.9, MySQL 8.4.13, and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 4 tests, 0 failures.
- Live API: POST with address/department/courses returned 201; paginated list returned 200 with correct metadata; sorted list and JPQL high-scorer query returned 200.
- A direct MySQL join returned `Devika Rao | Computer Science | Mysuru | 2` for the saved student and courses.
- A live serialization error found during the first API check was fixed by eagerly loading the Student-to-Department association; all live checks passed after the fix.
- A live paginated JPA response with joined department, address, and course data is captured in [screenshots/day-03-advanced-jpa.png](screenshots/day-03-advanced-jpa.png).
