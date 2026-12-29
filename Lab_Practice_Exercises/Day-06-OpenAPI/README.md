# Backend Lab 06: OpenAPI Documentation

## Objective
Publish a browsable Swagger UI and an OpenAPI description for the student CRUD API.

## Concepts covered
Springdoc OpenAPI, OpenAPI metadata, `@Tag`, `@Operation`, `@Parameter`, response codes, and request/response schemas.

## Requirements
JDK 21 (current workstation JDK 25), Maven 3.9+, and a browser. The Maven project uses `springdoc-openapi-starter-webmvc-ui` 2.10.3, the Boot 3.x line documented by springdoc.

## Run

```powershell
mvn test
mvn spring-boot:run
```

The server listens at `http://localhost:8086`.

## Open Swagger UI and execute requests

- Swagger UI: `http://localhost:8086/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8086/v3/api-docs`
- OpenAPI YAML: `http://localhost:8086/v3/api-docs.yaml`

In Swagger UI, expand Students, inspect the path parameter and optional `department` query parameter, then use **Try it out** for GET, POST, PUT, and DELETE. The POST body schema includes student fields and examples. A Postman collection is in `postman/Student-OpenAPI.postman_collection.json`.

## Verification
Test and live execution results will be recorded after Maven runs. No Swagger UI screenshots are claimed before an actual run.
## Verification
Verified on 28 Dec 2026 with Maven 3.9.9, Spring Boot 3.5.6, springdoc 2.10.3, and Java 25.0.1 (compiled with `--release 21`).

- `mvn test`: **BUILD SUCCESS** — 4 integration tests, 0 failures.
- Live Swagger UI `/swagger-ui/index.html` returned 200 and `/v3/api-docs` returned 200 with GET, POST, PUT, and DELETE paths.
- Live CRUD requests returned GET 200, POST 201, PUT 200, and DELETE 204.
- Screenshots remain pending a genuine browser capture. None have been fabricated.


Live Swagger UI: [screenshots/day-06-swagger-ui-final.png](screenshots/day-06-swagger-ui-final.png).
