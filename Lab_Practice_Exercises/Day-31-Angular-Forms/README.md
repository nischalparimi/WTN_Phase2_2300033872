# Day 31: Angular Forms

## Objective

Implement both template-driven and reactive student registration forms with validation messages, then submit valid registrations to the existing Spring Boot REST API.

## Requirements

Node.js 22.12+ (Node 22 line), npm 10+, Angular 21 from the lockfile, and the Day 01 Spring REST API.

## Fields and validation

Student name (required, minimum 3 characters), roll number (required, 4–12 alphanumeric/hyphen characters), email (required and valid), department (required), gender (required), and marks (0–100). Both form styles display field errors and submitted values.

## Start the API

Run Day 01 Spring Boot on port 8092. Its in-memory API accepts `studentName`, `department`, `email`, and `marks`. The current backend model does not store roll number or gender; both values remain visible in the Angular submission preview and are not sent as unsupported API fields.

## Run the Angular app

```powershell
npm ci
npm start
```

The dev proxy forwards `/api/**` to `http://localhost:8092/**`. Open <http://localhost:4200/>. Complete either form with valid values and verify the API returns the new student ID. Run `npm run build` and `npm test -- --watch=false`.

## Verification

- Production build passed.
- 6 test files and 7 tests passed, including reactive required validation and a mocked Spring POST.
- A live temporary student was POSTed through the proxy and deleted through the proxy after verification.
- Genuine browser capture: [screenshots/angular-day-31-forms.png](screenshots/angular-day-31-forms.png).
