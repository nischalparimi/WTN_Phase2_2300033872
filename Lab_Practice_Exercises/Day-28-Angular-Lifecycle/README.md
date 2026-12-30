# Day 28: Angular Lifecycle

## Objective

Observe Angular's component lifecycle hooks, how input changes affect a child, and how `ngOnDestroy` cleans up a pending timer.

## Requirements

Node.js 22.12+ (Node 22 line), npm 10+, Angular 21 as locked in `package-lock.json`.

## Lifecycle hooks demonstrated

`ngOnChanges`, `ngOnInit`, `ngDoCheck`, `ngAfterContentInit`, `ngAfterContentChecked`, `ngAfterViewInit`, `ngAfterViewChecked`, and `ngOnDestroy`. Hooks call `console.log` and add a visible event to the panel. The child reads its view with `@ViewChild`, renders projected content, and clears a timeout during destruction.

## Run and verify

```powershell
npm ci
npm start
```

Open <http://localhost:4200/>. Change the child input to observe `ngOnChanges`; destroy and mount the child to observe cleanup. Check the browser console for the hook trace. Run `npm run build` and `npm test -- --watch=false`.

## Source map

- `src/app/components/student/student.ts` controls mount/unmount and the input value.
- `src/app/components/student-lifecycle/student-lifecycle.ts` implements the eight hooks and timeout cleanup.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build succeeded; `npm test -- --watch=false` passed 7 tests across 5 files. The development server returned HTTP 200 on port 4228. Reviewed the existing screenshot showing lifecycle controls and the visible hook trace. No source or screenshot files were changed.


## Problem Statement

The component needs to demonstrate behavior at Angular initialization, input update, view, and destruction lifecycle points.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner.

## Implementation Details

Observe Angular's component lifecycle hooks, how input changes affect a child, and how `ngOnDestroy` cleans up a pending timer.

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

The lifecycle example renders and exposes the hook behavior described in the README.

## Screenshots

[angular-day-28-final.png](screenshots/angular-day-28-final.png)

## Learning Outcomes

`ngOnChanges`, `ngOnInit`, `ngDoCheck`, `ngAfterContentInit`, `ngAfterContentChecked`, `ngAfterViewInit`, `ngAfterViewChecked`, and `ngOnDestroy`. Hooks call `console.log` and add a visible event to the panel. The child reads its view with `@ViewChild`, renders projected content, and clears a timeout during destruction.
