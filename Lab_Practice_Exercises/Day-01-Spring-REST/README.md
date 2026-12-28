# Backend Lab 01: Spring REST API Fundamentals

## Objective
Build a small Spring Boot REST API to create, read, update and delete student records.

## Concepts covered
Spring Boot startup, REST controllers, HTTP methods and status codes, JSON request/response bodies, path variables, constructor dependency injection, bean validation, and an in-memory service.

## Requirements
- JDK 21 (JDK 25 is currently detected on the author's machine; install/select JDK 21 to match the assignment)
- Apache Maven 3.9 or newer
- VS Code with Extension Pack for Java and Spring Boot Extension Pack, or another Java IDE
- Postman (optional; curl.exe examples are included)

No MySQL setup is needed for Lab 01. Data is held in memory and resets when the app restarts.

## Run in PowerShell
From this folder:

```powershell
mvn spring-boot:run
```

The server listens at `http://localhost:8080` by default. Stop it with Ctrl+C. React Lab 09 runs the API on port 8090 and uses this controller's CORS allowance for the local Vite origin `http://localhost:5173`.

## API and manual testing

| Method | URL | Expected result |
|---|---|---|
| GET | `/students` | 200 and the initial two students |
| GET | `/students/1` | 200 and Asha Rao |
| GET | `/students/999` | 404 |
| POST | `/students` | 201 and a new student with an assigned ID |
| PUT | `/students/1` | 200 and the updated student |
| DELETE | `/students/1` | 204; repeating the delete returns 404 |

For POST, select Body → raw → JSON in Postman and send:

```json
{"studentName":"Meera Shah","department":"Computer Science","email":"meera@example.com","marks":91}
```

For PUT, send the same shape with changed values to `/students/1`. POST/PUT reject missing names/departments/emails, malformed email addresses, and marks outside 0–100 with HTTP 400.

An importable Postman collection is in `postman/Student-REST-API.postman_collection.json`.

## Expected output
`GET /students` returns a JSON array containing Asha Rao and Rahul Das. The POST response includes a generated `studentId` and status 201. A missing ID returns status 404.

## Verification and screenshots
Unit and MockMvc tests are in `src/test/java`. Their execution status is recorded below after running them. Save genuine Postman screenshots in `screenshots/` only after a real run.

The endpoint table above is the manual Postman checklist. Automated service and controller tests are included under `src/test/java`; see Verification below.

## Verification

Verified on 28 Dec 2026 using Maven 3.9.9 and Spring Boot 3.5.6. The project compiles with `--release 21` and was run on the installed Java 25.0.1 runtime (JDK 21 is not installed).

- `mvn test`: **BUILD SUCCESS** — 8 tests, 0 failures, 0 errors.
- Live HTTP checks were run on port 8081 because port 8080 was already occupied: GET list 200; GET existing student 200; GET missing student 404; POST 201; PUT 200; DELETE 204; invalid POST 400.
- No screenshots are included yet. Capture genuine Postman screenshots of GET list, successful POST, and 404 after opening the collection and running the API locally; save them under `screenshots/`.

## Useful commands

```powershell
mvn test
mvn spring-boot:run
```

If port 8080 is occupied, run on another port:

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

The machine used for verification has Maven 3.9.9 in the local Maven wrapper cache, though `mvn` is not on PATH. Install Maven and JDK 21 for the usual commands and to run with the assignment's target JDK. The code's Java 21 compatibility was checked at compile time by Maven; runtime verification used Java 25.0.1.
