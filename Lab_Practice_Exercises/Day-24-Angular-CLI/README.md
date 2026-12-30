# Angular CLI Workspace (Lab 02)

## Objective

Create an Angular application with the Angular CLI and practice the generated workspace structure and reusable standalone components.

## Concepts covered

- Angular CLI project scaffolding and npm scripts.
- `src`, `src/app`, `public`, `angular.json`, `package.json`, and `src/main.ts`.
- Standalone components and component composition.
- Component templates and scoped CSS.

## Requirements

- Node.js 22.12 or newer in the Node 22 line (Angular 21 supports Node `^22.12.0`).
- npm (the lockfile was generated with npm 10.9.3).
- Angular CLI 21.2.28, pinned in the project dependencies.

## Install and run (PowerShell)

From this folder:

```powershell
npm ci
npm start
```

Open <http://localhost:4200/>. Stop the dev server with `Ctrl+C`.

To recreate the project with the same CLI major/minor line:

```powershell
npx @angular/cli@21.2.28 new angular-cli-lab --directory . --routing --style css --skip-git --package-manager npm --defaults
```

The checked-in `package.json` and `package-lock.json` are the source of truth for the finished project.

## Workspace guide

- `src/main.ts` bootstraps the root component.
- `src/app/app.ts`, `app.html`, and `app.css` define the root component and compose the page.
- `src/app/components/header`, `home`, `student`, and `footer` each hold a standalone component, template, CSS, and generated component spec.
- `public/` contains static assets served from the site root.
- `angular.json` configures Angular CLI build, serve, and test targets.
- `package.json` defines dependencies and the `start`, `build`, and `test` scripts; `package-lock.json` locks resolved package versions.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. The production `ng build` succeeded. `ng test --watch=false` passed 6 tests across 5 spec files. Started the Angular development server on port 4201; `/` returned HTTP 200. Reviewed the existing screenshot showing the workspace and composed student component. The restricted sandbox initially denied Angular's child-process spawn with `spawn EPERM`; build, tests, and runtime succeeded when rerun with the permitted process-launch context. No source or screenshot files were changed.


## Notes

The CLI scaffold's initial package installation failed in this Windows environment. Dependencies were installed with `npm install --legacy-peer-deps`; the committed lockfile records that working dependency tree. `npm audit` reports advisories in development/build tooling. `npm audit fix` offered no non-breaking fix for this Angular 21 dependency set; do not use `--force` here because it proposes a major Angular upgrade. Review/update the toolchain deliberately when Angular 22 is supported by the installed Node version.

## Problem Statement

The Angular exercise needs a correctly structured CLI workspace that can serve, build, and test an application.

## Technologies Used

TypeScript; Angular; Angular CLI; Node.js; npm; configured Angular test runner.

## Implementation Details

- Angular CLI project scaffolding and npm scripts.
- `src`, `src/app`, `public`, `angular.json`, `package.json`, and `src/main.ts`.
- Standalone components and component composition.
- Component templates and scoped CSS.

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

Use the existing run/setup sections in this order: [Install and run (PowerShell)](#install-and-run-powershell). They retain the complete commands, configuration, and port notes.

## Expected Output

The Angular development server renders the composed workspace page.

## Screenshots

[angular-lab-02.png](screenshots/angular-lab-02.png)

## Learning Outcomes

- Angular CLI project scaffolding and npm scripts.
- `src`, `src/app`, `public`, `angular.json`, `package.json`, and `src/main.ts`.
- Standalone components and component composition.
- Component templates and scoped CSS.
