# Day 29: Angular Services and Dependency Injection

## Objective

Move student data operations into an injectable StudentService and use Angular dependency injection to share the service with the component.

## Requirements

Node.js 22.12+ (Node 22 line), npm 10+, and the Angular 21 dependencies in this project's lockfile.

## Concepts covered

- `@Injectable({ providedIn: 'root' })` and `inject(StudentService)`.
- `getStudents`, `getStudentById`, `addStudent`, `updateStudent`, and `deleteStudent`.
- Component state refresh, search, and basic in-memory CRUD.

## Run and verify

```powershell
npm ci
npm start
```

Open <http://localhost:4200/>. Add a student, edit a record, delete a record, and search by name/department/email. Run `npm run build` and `npm test -- --watch=false`; the service tests cover lookup and CRUD behavior.

## Source map

- `src/app/services/student.service.ts` owns the in-memory data and CRUD methods.
- `student.model.ts` defines the record and draft types.
- `src/app/components/student/student.ts` injects the service and drives the page.

## Screenshot

The production build passed and all 9 tests passed. A browser capture from the running app is screenshots/angular-day-29.png.

## Problem Statement

Multiple Angular views need a shared student service provided through dependency injection.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner.

## Implementation Details

- `@Injectable({ providedIn: 'root' })` and `inject(StudentService)`.
- `getStudents`, `getStudentById`, `addStudent`, `updateStudent`, and `deleteStudent`.
- Component state refresh, search, and basic in-memory CRUD.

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

The student page reflects the operations provided by its injected service.

## Screenshots

[angular-day-29.png](screenshots/angular-day-29.png)

## Learning Outcomes

- `@Injectable({ providedIn: 'root' })` and `inject(StudentService)`.
- `getStudents`, `getStudentById`, `addStudent`, `updateStudent`, and `deleteStudent`.
- Component state refresh, search, and basic in-memory CRUD.
