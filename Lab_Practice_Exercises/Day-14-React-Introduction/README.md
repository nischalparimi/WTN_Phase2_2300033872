# React Lab 01: Introduction and Setup

## Objective

Create a React application with Vite and render a reusable `Welcome` component with student information.

## Concepts covered

- Node.js and npm project setup.
- Vite's development server and production build.
- `package.json`, `index.html`, `src/main.jsx`, and `src/App.jsx`.
- JSX, component imports/exports, props, and CSS.

## Requirements

- Node.js 22.12+ and npm. This workstation has Node.js 22.19.0 and npm 10.9.3.
- Install dependencies from this folder with `npm install`.

## Run

```powershell
npm install
npm run dev
```

Open the local URL printed by Vite. The page shows a greeting and a sample student's name, department, and email. Edit the props in `src/App.jsx` to display another student.

Build the production bundle with `npm run build`.

## File guide

- `index.html` is Vite's browser entry page.
- `src/main.jsx` mounts React into the page's root element.
- `src/App.jsx` composes the page and supplies student props.
- `src/components/Welcome.jsx` renders the greeting and student details.
- `src/index.css` contains global styles; `src/App.css` styles this lab's content.
- `package.json` lists React, Vite, and the project scripts.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. `npm run build` and `npm run lint` succeeded. No automated test script is defined. Started Vite on port 5174; `/` returned HTTP 200. Reviewed the existing screenshot: it shows the Welcome page and Asha Rao's displayed student details. No source or screenshot files were changed.
## Problem Statement

A developer needs a minimal React application with a working Vite entry point and repeatable development and build commands.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint.

## Implementation Details

- Node.js and npm project setup.
- Vite's development server and production build.
- `package.json`, `index.html`, `src/main.jsx`, and `src/App.jsx`.
- JSX, component imports/exports, props, and CSS.

## Project Structure

- .gitignore
- .oxlintrc.json
- index.html
- package.json
- package-lock.json
- public/
- src/
- src/assets/
- vite.config.js

## Steps to Execute

Use the existing run/setup sections in this order: [Run](#run). They retain the complete commands, configuration, and port notes.

## Expected Output

The development server renders the introductory React page and the configured production build completes.

## Screenshots

[react-lab-01.png](screenshots/react-lab-01.png)

## Learning Outcomes

- Node.js and npm project setup.
- Vite's development server and production build.
- `package.json`, `index.html`, `src/main.jsx`, and `src/App.jsx`.
- JSX, component imports/exports, props, and CSS.
