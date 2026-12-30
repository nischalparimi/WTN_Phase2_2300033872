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

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build succeeded with an initial bundle of 734.13 kB raw and no budget warning; `npm test -- --watch=false` passed 8 tests across 6 files. The Angular app returned HTTP 200. Through its API proxy, the existing list loaded; a temporary student was created (201), updated (200), and deleted (204). Reviewed the existing screenshot showing the Material dashboard, table, search, paging, and actions. The Day 01 API is in-memory; no pre-existing records were changed. No source or screenshot files were changed.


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
