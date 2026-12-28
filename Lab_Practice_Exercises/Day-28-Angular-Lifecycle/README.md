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

## Screenshot

`npm run build` succeeded and all 7 tests passed. The live app screenshot is [screenshots/angular-day-28-final.png](screenshots/angular-day-28-final.png).

