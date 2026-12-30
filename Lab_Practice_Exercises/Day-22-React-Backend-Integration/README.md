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
cd ../Day-01-Spring-REST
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

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. React production build and Oxlint succeeded; no frontend test script is defined. Started the React UI and Lab 01 Spring API: the frontend returned HTTP 200, the API CORS preflight for `http://localhost:5173` returned 200, and the API list returned the two existing students. A temporary in-memory student was created (201), updated (200), and deleted (204). The existing screenshot shows the API-backed list and controls. No pre-existing data or source/screenshot files were changed.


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
