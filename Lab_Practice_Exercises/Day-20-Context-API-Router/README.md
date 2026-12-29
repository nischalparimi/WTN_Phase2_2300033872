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

Independent Vite 8.4.6 project using React Router v7 declarative mode. `npm run build` and `npm run lint` passed. A genuine browser visit to `/students` while signed out redirected to the Login route; the resulting capture is in `screenshots/react-lab-07-protected-redirect.png`. The official docs describe `BrowserRouter`, `Routes`, and `Route` in [Routing](https://reactrouter.com/start/declarative/routing).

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
