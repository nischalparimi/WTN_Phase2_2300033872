# React Lab 08: Routing and Node.js

## Objective

Implement nested student routes and dynamic student IDs in React Router, plus a basic Node.js HTTP server that returns student JSON.

## Concepts covered

- Nested routes with `Outlet`, dynamic `:studentId`, `useParams`, and `NavLink`.
- Node.js built-in modules: `http`, `fs`, and `url`.
- JSON files, `Buffer`, and `fs.createReadStream`.
- npm scripts and a separate Node HTTP process.

## Requirements and run

Use Node.js 22.12+ and npm. Install dependencies with `npm install`; React Router is listed in `package.json`.

Start the React app:

```powershell
npm run dev
```

In another terminal start Node:

```powershell
npm run server
```

Use the browser to navigate Home → Students → a student ID, and follow the Node server links. The Node API listens on `http://localhost:3001`; set `PORT` to change it.

## Node API

- `GET /students` reads `server/students.json` and returns a JSON array encoded into a `Buffer`.
- `GET /students/{id}` returns one student or a JSON 404.
- `GET /students-stream` streams the JSON file with `fs.createReadStream`.
- Other methods return 405.

## Verification

`npm run build` and `npm run lint` passed. Live Node checks returned 3 rows from both list and stream endpoints, student 2 as Rahul Das, 404 for student 999, and 405 for POST. A genuine browser screenshot of the `/students/2` nested dynamic route is in `screenshots/react-lab-08.png`.

## Problem Statement

A routed React interface needs a Node.js API that supplies student data and the documented HTTP responses.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint. Node.js HTTP API.

## Implementation Details

- Nested routes with `Outlet`, dynamic `:studentId`, `useParams`, and `NavLink`.
- Node.js built-in modules: `http`, `fs`, and `url`.
- JSON files, `Buffer`, and `fs.createReadStream`.
- npm scripts and a separate Node HTTP process.

## Project Structure

- .gitignore
- .oxlintrc.json
- index.html
- package.json
- package-lock.json
- public/
- server/
- src/
- src/assets/
- vite.config.js

## Steps to Execute

Use the existing run/setup sections in this order: [Requirements and run](#requirements-and-run), [Node API](#node-api). They retain the complete commands, configuration, and port notes.

## Expected Output

The documented student routes render the Node API data and response cases.

## Screenshots

[react-lab-08.png](screenshots/react-lab-08.png)

## Learning Outcomes

- Nested routes with `Outlet`, dynamic `:studentId`, `useParams`, and `NavLink`.
- Node.js built-in modules: `http`, `fs`, and `url`.
- JSON files, `Buffer`, and `fs.createReadStream`.
- npm scripts and a separate Node HTTP process.
