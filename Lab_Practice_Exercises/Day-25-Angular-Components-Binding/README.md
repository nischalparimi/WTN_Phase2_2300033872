# Components and Data Binding (Lab 03)

## Objective

Build a student profile with interpolation, property binding, event binding, and two-way binding through `ngModel`.

## Concepts

Standalone Angular components, component composition, `[(ngModel)]`, `[class.hidden]`, `(click)`, and `FormsModule`.

## Run

Requirements: Node.js 22.12+ (Node 22 line), npm 10+.

```powershell
npm ci
npm start
```

Open <http://localhost:4200/>. Edit the name, department, and marks. The heading and summary update as you type. The button hides or shows the summary.

## Project guide

- `src/app/app.ts` and `app.html` compose the page and student component.
- `src/app/components/student/student.ts` stores the profile state and click handler.
- `student.html` demonstrates interpolation, property, event, and two-way bindings.
- `student.css` styles the profile card.
- `angular.json`, `package.json`, and `package-lock.json` define the CLI workspace and dependencies.

## Verify

```powershell
npm run build
npm test -- --watch=false
```

The live app was captured at screenshots/angular-day-25.png.

## Verification Results

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build succeeded; `npm test -- --watch=false` passed 7 tests across 5 files. The development server returned HTTP 200 on port 4225. Reviewed the existing screenshot showing the student profile, bound fields, summary, and visibility control. No source or screenshot files were changed.

## Problem Statement

The Angular page needs component boundaries and bindings that display data and respond to events.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner.

## Implementation Details

Standalone Angular components, component composition, `[(ngModel)]`, `[class.hidden]`, `(click)`, and `FormsModule`.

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

Use the existing run/setup sections in this order: [Run](#run). They retain the complete commands, configuration, and port notes.

## Expected Output

The page renders the Angular component data and binding interactions.

## Screenshots

[angular-day-25.png](screenshots/angular-day-25.png)

## Learning Outcomes

Standalone Angular components, component composition, `[(ngModel)]`, `[class.hidden]`, `(click)`, and `FormsModule`.
