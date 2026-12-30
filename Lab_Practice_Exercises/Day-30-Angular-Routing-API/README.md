# Day 30: Angular Routing and REST API Integration

## Objective

Use Angular routes and `HttpClient` to read and create records through the Spring Data JPA API backed by the Lab 02 MySQL database.

## Requirements

Node.js 22.12+ (Node 22 line), npm 10+, Angular 21 dependencies from the lockfile, and the Day 02 Spring Boot/MySQL service.

## Routes

- `/home`: landing page.
- `/students`: loading state, API-backed list, errors, and links to details.
- `/students/:id`: dynamic student detail lookup.
- `/add-student`: validated template-driven registration form posting to Spring.

## Start the backend

Start MySQL according to `Day-02-Spring-Data-JPA/README.md`, then run that Spring Boot app on port 8082. The database password must stay in local environment configuration; never commit it.

## Run the Angular app

```powershell
npm ci
npm start
```

The Angular dev server proxies `/api/**` to `http://localhost:8082/**` and removes the `/api` prefix. Open <http://localhost:4200/>. Visit **Students**, open a detail, and submit a new valid record. Use `npm run build` and `npm test -- --watch=false` for local checks.

## Implementation

- `src/app/app.routes.ts` declares the four required routes.
- `src/app/app.config.ts` provides the router and `HttpClient`.
- `src/app/services/student-api.service.ts` wraps GET list/detail and POST calls.
- `proxy.conf.json` maps same-origin `/api` requests to the Spring service.
- Page components report loading, API errors, and empty results. Async results call `ChangeDetectorRef.markForCheck()` for Angular's zoneless change detection.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build succeeded; `npm test -- --watch=false` passed 8 tests across 6 files. Routes `/home`, `/students`, `/students/1`, and `/add-student` returned HTTP 200. The `/api/students` proxy returned the existing Nila Sen row, and `/api/students/1` returned its detail. A temporary student was created through the proxy (201), read back by ID, deleted (204), and then returned 404. Day 02 Spring Boot connected to MySQL on port 3307 with Hibernate schema mode overridden to `validate`, so this run made no schema changes. Existing screenshots were reviewed: one shows the loading state and the other shows the loaded row. No pre-existing database records, source, or screenshots were changed.
## Problem Statement

Student list and detail views need Angular routing and data from the Spring REST API.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner. Spring Boot REST API and Angular HttpClient/proxy.

## Implementation Details

- `src/app/app.routes.ts` declares the four required routes.
- `src/app/app.config.ts` provides the router and `HttpClient`.
- `src/app/services/student-api.service.ts` wraps GET list/detail and POST calls.
- `proxy.conf.json` maps same-origin `/api` requests to the Spring service.
- Page components report loading, API errors, and empty results. Async results call `ChangeDetectorRef.markForCheck()` for Angular's zoneless change detection.

## Project Structure

- .editorconfig
- .gitignore
- .prettierrc
- .vscode/
- angular.json
- package.json
- package-lock.json
- proxy.conf.json
- public/
- src/
- src/app/
- tsconfig.app.json
- tsconfig.json
- tsconfig.spec.json

## Steps to Execute

Use the existing run/setup sections in this order: [Start the backend](#start-the-backend), [Run the Angular app](#run-the-angular-app). They retain the complete commands, configuration, and port notes.

## Expected Output

The list and detail routes display API-backed student records through the configured proxy.

## Screenshots

[angular-day-30-live.png](screenshots/angular-day-30-live.png)
[angular-day-30-students.png](screenshots/angular-day-30-students.png)

## Learning Outcomes

- `src/app/app.routes.ts` declares the four required routes.
- `src/app/app.config.ts` provides the router and `HttpClient`.
- `src/app/services/student-api.service.ts` wraps GET list/detail and POST calls.
- `proxy.conf.json` maps same-origin `/api` requests to the Spring service.
- Page components report loading, API errors, and empty results. Async results call `ChangeDetectorRef.markForCheck()` for Angular's zoneless change detection.
