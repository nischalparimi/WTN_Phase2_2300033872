# React Lab 06: Higher-Order Components and Render Props

## Objective

Add shared logging behavior to StudentList and CourseList with a higher-order component, then share filter state through a render-props component.

## Concepts covered

- Normal function components.
- Higher-order component composition and props forwarding.
- `useEffect` for logging after render.
- Render props for sharing stateful search behavior.

## Requirements and run

Use Node.js 22.12+ and npm. In this folder run `npm install`, then `npm run dev`. Open the Vite URL. Open developer tools to see `withLogger` output and type in the render-props search field.

Run `npm run build` and `npm run lint` to verify.

## Expected output

Student and course lists render with the HOC wrapper; typing filters the combined student/course list via the render callback. The first panel shows the same student through a normal component for comparison.

## Verification

Independent Vite 8.4.6 React project. `npm run build` and `npm run lint` passed. A genuine screenshot of all three patterns is in `screenshots/react-lab-06.png`.

## Problem Statement

Shared component behavior and flexible rendering need examples of higher-order components and render props.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint.

## Implementation Details

- Normal function components.
- Higher-order component composition and props forwarding.
- `useEffect` for logging after render.
- Render props for sharing stateful search behavior.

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

[react-lab-06.png](screenshots/react-lab-06.png)

## Learning Outcomes

- Normal function components.
- Higher-order component composition and props forwarding.
- `useEffect` for logging after render.
- Render props for sharing stateful search behavior.
