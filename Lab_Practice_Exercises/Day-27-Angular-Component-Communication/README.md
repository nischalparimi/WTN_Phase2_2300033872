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

## Screenshot

`npm run build` succeeded and all 7 tests passed. A running browser capture is saved in [screenshots/angular-day-27.png](screenshots/angular-day-27.png).

