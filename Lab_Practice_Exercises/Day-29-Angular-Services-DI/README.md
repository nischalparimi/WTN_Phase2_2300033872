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

The production build passed and all 9 tests passed. A browser capture from the running app is [screenshots/angular-day-29.png](screenshots/angular-day-29.png).

