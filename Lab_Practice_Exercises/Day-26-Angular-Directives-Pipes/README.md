# Day 26: Angular Directives and Pipes

## Objective

Build a filterable student directory using Angular control flow, legacy structural directives, style/class directives, and common display pipes.

## Requirements and dependencies

Node.js 22.12+ (Node 22 line), npm 10+, and Angular 21 from the committed package lock. Run `npm ci` in this folder.

## Concepts and implementation

- `@if`, `@for`, and `@switch` handle list state and card/table view selection.
- `*ngIf`, `*ngFor`, and `*ngSwitch` show the structural directive equivalents.
- `ngClass` and `ngStyle` mark student status.
- `uppercase`, `lowercase`, `date`, `currency`, and `number` pipes format fields.
- A department select filters the student list; the view select switches between cards and a table.

## Run and verify

```powershell
npm ci
npm start
```

Open <http://localhost:4200/>. Select a department and switch the view. Verify the visible student count, formatted values, and empty state. Run `npm run build` and `npm test -- --watch=false` for compile and unit-test checks.

## Files

The implementation is in `src/app/components/student/`; `src/app/app.html` provides the page shell. `package.json`, `package-lock.json`, and `angular.json` define the Angular CLI workspace.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build succeeded; `npm test -- --watch=false` passed 7 tests across 5 files. The development server returned HTTP 200 on port 4226. Reviewed the existing screenshot showing department and view selectors, cards, status styles, and pipe-formatted values. No source or screenshot files were changed.


## Problem Statement

The Angular view needs directives for view behavior and pipes for value presentation.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner.

## Implementation Details

Build a filterable student directory using Angular control flow, legacy structural directives, style/class directives, and common display pipes.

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

Use the existing run/setup sections in this order: [Run and verify](#run-and-verify). They retain the complete commands, configuration, and port notes.

## Expected Output

The page renders directive-controlled content and the values formatted by the pipes.

## Screenshots

[angular-day-26.png](screenshots/angular-day-26.png)

## Learning Outcomes

After completing this lab, the learner can explain and apply the behavior described by the objective and implementation sections.
