# React Lab 02: Components and JSX

## Objective

Compose a student directory from Header, Footer, StudentList, StudentCard, and StudentDetails components. Display five student records.

## Concepts covered

- Function components and JSX.
- Parent-to-child props.
- Component composition and list rendering with stable keys.
- Semantic HTML and reusable presentation.

## Requirements and run

Use Node.js 22.12+ and npm. From this folder run:

```powershell
npm install
npm run dev
```

Open the local address printed by Vite. The page displays five records with department, email, and marks. Run `npm run build` to create the production bundle.

## Component map

`App` supplies the records to `StudentList`; `StudentList` maps each record to a `StudentCard`; each card delegates its fields to `StudentDetails`. `Header` and `Footer` frame the page.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. `npm run build` and `npm run lint` succeeded; no automated test script is defined. Started Vite on port 5175; `/` and `/src/App.jsx` returned HTTP 200. Reviewed the existing screenshot: it shows five student records rendered in the directory. No source or screenshot files were changed.
## Problem Statement

The interface needs small reusable React components instead of one monolithic view.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint.

## Implementation Details

- Function components and JSX.
- Parent-to-child props.
- Component composition and list rendering with stable keys.
- Semantic HTML and reusable presentation.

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

Use the existing run/setup sections in this order: [Requirements and run](#requirements-and-run). They retain the complete commands, configuration, and port notes.

## Expected Output

The page renders the component examples composed by the application.

## Screenshots

[react-lab-02.png](screenshots/react-lab-02.png)

## Learning Outcomes

- Function components and JSX.
- Parent-to-child props.
- Component composition and list rendering with stable keys.
- Semantic HTML and reusable presentation.
