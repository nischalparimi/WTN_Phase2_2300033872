# React Lab 07: Context API and React Router

## Objective

Create Home, Students, Courses, and About routes. Share a demo authentication state through Context and protect the student dashboard.

## Concepts covered

- React Router declarative routes, links, and browser history.
- Context provider and `useContext` for authentication state.
- Protected route redirect with return-to-dashboard behavior.
- Local sign-in and sign-out state.

## Requirements and run

Use Node.js 22.12+ and npm. In this folder run `npm install`, then `npm run dev`. Open the Vite URL. Select Students while signed out to see the Login redirect; enter a display name to open the dashboard. Sign out to protect it again.

Run `npm run build` and `npm run lint`.

## Expected output

Home, Courses, and About are public routes. `/students` is protected. The demo context stores a local display name only; it is for routing practice and does not provide real authentication or security.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. Production build and Oxlint both succeeded; no automated test script is defined. Vite returned HTTP 200 for `/`, `/students`, `/courses`, and `/about` on port 5190; route components and the protected-route implementation were inspected. The existing screenshot shows the signed-out Login view associated with the protected students route. No source or screenshot files were changed.


## Problem Statement

Shared application values and multiple screens need React Context and client-side routing.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint. React Context API and React Router.

## Implementation Details

- React Router declarative routes, links, and browser history.
- Context provider and `useContext` for authentication state.
- Protected route redirect with return-to-dashboard behavior.
- Local sign-in and sign-out state.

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

## Screenshots

[react-lab-07-protected-redirect.png](screenshots/react-lab-07-protected-redirect.png)

## Learning Outcomes

- React Router declarative routes, links, and browser history.
- Context provider and `useContext` for authentication state.
- Protected route redirect with return-to-dashboard behavior.
- Local sign-in and sign-out state.
