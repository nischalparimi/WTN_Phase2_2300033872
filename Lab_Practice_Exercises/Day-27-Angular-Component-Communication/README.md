# Day 27: Angular Component Communication

## Objective

Create a parent student list and reusable child cards. Pass student objects down with `@Input` and report selection back with `@Output` and `EventEmitter`.

## Requirements

Node.js 22.12+ (Node 22 line), npm 10+, Angular 21 dependencies in the lockfile.

## Implementation

- `src/app/components/student/student.ts` is the parent and owns the student data and selected student state.
- `src/app/components/student-card/student-card.ts` defines the reusable child card and its required `student` input and `selected` output.
- The parent template renders three cards and handles the emitted selected student.

## Run and test

```powershell
npm ci
npm start
```

Open <http://localhost:4200/> and click a card's **View profile** button. The selected name and department appear below the list. Verify compilation and tests with `npm run build` and `npm test -- --watch=false`.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build succeeded; `npm test -- --watch=false` passed 7 tests across 5 files. The development server returned HTTP 200 on port 4227. Reviewed the existing screenshot showing three child student cards with profile buttons and the selected-profile output area. No source or screenshot files were changed.


## Problem Statement

A parent and child component need explicit input data flow and output events.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner.

## Implementation Details

- `src/app/components/student/student.ts` is the parent and owns the student data and selected student state.
- `src/app/components/student-card/student-card.ts` defines the reusable child card and its required `student` input and `selected` output.
- The parent template renders three cards and handles the emitted selected student.

## Project Structure

- .editorconfig
- .gitignore
- .prettierrc
- .vscode/
- angular.json
- package.json
- package-lock.json
- public/
- src/
- src/app/
- tsconfig.app.json
- tsconfig.json
- tsconfig.spec.json

## Steps to Execute

Use the existing run/setup sections in this order: [Run and test](#run-and-test). They retain the complete commands, configuration, and port notes.

## Expected Output

The parent and child views show the configured input values and emitted event result.

## Screenshots

[angular-day-27.png](screenshots/angular-day-27.png)

## Learning Outcomes

- `src/app/components/student/student.ts` is the parent and owns the student data and selected student state.
- `src/app/components/student-card/student-card.ts` defines the reusable child card and its required `student` input and `selected` output.
- The parent template renders three cards and handles the emitted selected student.
