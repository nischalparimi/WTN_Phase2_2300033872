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

Created with the official Vite React template using `npm create vite@latest . -- --template react --yes`. Installed with Node.js 22.19.0 and npm 10.9.3; the generated Vite version is 8.4.6. `npm run build` succeeded. A live Vite server returned HTTP 200 for `/` and `/src/App.jsx`, including the Welcome component props. A genuine Edge headless browser capture is in `screenshots/react-lab-01.png`. Node.js 22.19 meets Vite's current minimum of 22.12. Vite setup guidance: [Getting Started](https://vite.dev/guide/).
