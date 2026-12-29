# React Lab 09: Backend Integration

## Objective

Connect a React Student Management UI to the existing Spring Boot Student API from Backend Lab 01.

## Concepts covered

- `fetch` for REST GET, POST, PUT, and DELETE.
- Search, loading, saving, and error states.
- Create, edit, update, delete, and refresh student records.
- CORS for local Vite development.

## Requirements and run

Use Node.js 22.12+, npm, and Java 21+. The React UI defaults to `http://localhost:8090`; copy `.env.example` to `.env.local` to change `VITE_API_BASE_URL`.

Start the Spring Boot Lab 01 app in one terminal on port 8090:

```powershell
cd ../01-Backend-Spring-Boot/01-Spring-REST-API
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8090"
```

Then in this folder:

```powershell
npm install
npm run dev
```

Open the Vite URL at port 5173. Use the form and list to create, search, edit, and delete records. Run `npm run build` and `npm run lint` to verify the frontend.

## Expected output

The initial Asha Rao and Rahul Das rows load from Spring Boot. Create and update requests refresh the list; delete removes a row. If the API is unavailable, a readable error appears. Backend validation errors are also shown.

## Verification

Backend Lab 01 allows CORS from `http://localhost:5173`. Its Maven suite passed with the added preflight test. Live preflight returned 200 with the allowed origin, and React loaded the two existing Spring Boot student records. `npm run build` and `npm run lint` passed. A genuine screenshot of the API-backed React list is in `screenshots/react-lab-09.png`.

## Problem Statement

The React student view needs to display records fetched from the Spring REST API.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint. Spring Boot REST API.

## Implementation Details

- `fetch` for REST GET, POST, PUT, and DELETE.
- Search, loading, saving, and error states.
- Create, edit, update, delete, and refresh student records.
- CORS for local Vite development.

## Project Structure

- .env.example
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

## Screenshots

[react-lab-09.png](screenshots/react-lab-09.png)

## Learning Outcomes

- `fetch` for REST GET, POST, PUT, and DELETE.
- Search, loading, saving, and error states.
- Create, edit, update, delete, and refresh student records.
- CORS for local Vite development.
