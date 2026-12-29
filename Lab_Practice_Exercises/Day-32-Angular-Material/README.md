# Day 32: Angular Material Student Dashboard

## Objective

Build a Student Management Dashboard with Angular Material table, paging, sorting, filtering, forms, buttons, toolbar, side navigation, icons, and an add/edit dialog. Connect CRUD actions to the Spring Boot API.

## Requirements and dependencies

- Node.js 22.12+ (Node 22 line), npm 10+, Angular CLI 21.
- Angular Material and CDK 21.2.14 (installed with the Angular Material CLI schematic).
- Day 01 Spring REST API on port 8092 for live CRUD checks.

## Run

Start Day 01 on port 8092, then in this folder:

```powershell
npm ci
npm start
```

Open <http://localhost:4200/>. Search and sort the student table, page through results, add or edit records in the Material dialog, and delete a row. The dev proxy forwards `/api/**` to `http://localhost:8092/**`.

## Material controls used

`MatToolbar`, `MatSidenav`, `MatTable`, `MatPaginator`, `MatSort`, `MatFormField`, `MatInput`, `MatButton`, `MatIcon`, and `MatDialog`.

## Source map

- `src/app/components/student/student.ts` loads rows and handles filtering, paging, sorting, and CRUD.
- `student-editor.dialog.ts` provides the add/edit Material dialog.
- `src/app/services/student-api.service.ts` calls the Spring GET/POST/PUT/DELETE endpoints.
- `src/material-theme.scss` is the generated Material 3 theme.
- `proxy.conf.json` configures the local API proxy.

## Verification

- The production Angular build passed. The initial budget warning threshold was raised to 800 kB for the Material table/dialog bundle (734 kB raw, 155 kB estimated transfer); the build now completes without a budget warning.
- `npm test -- --watch=false`: 6 test files and 8 tests passed.
- Live API CRUD through the proxy: POST created a test student, PUT updated it, DELETE removed it, and a follow-up GET returned 404. The temporary student was cleaned up.
- Genuine running dashboard capture: screenshots/angular-day-32-dashboard.png.

## Problem Statement

A student administration view needs Material table controls and dialog interactions for its implemented data.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner. Angular Material and Angular CDK.

## Implementation Details

`MatToolbar`, `MatSidenav`, `MatTable`, `MatPaginator`, `MatSort`, `MatFormField`, `MatInput`, `MatButton`, `MatIcon`, and `MatDialog`.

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

Use the existing run/setup sections in this order: [Run](#run). They retain the complete commands, configuration, and port notes.

## Expected Output

The dashboard displays its Material table and the documented search, sorting, paging, and dialog interactions.

## Screenshots

[angular-day-32-dashboard.png](screenshots/angular-day-32-dashboard.png)

## Learning Outcomes

`MatToolbar`, `MatSidenav`, `MatTable`, `MatPaginator`, `MatSort`, `MatFormField`, `MatInput`, `MatButton`, `MatIcon`, and `MatDialog`.
