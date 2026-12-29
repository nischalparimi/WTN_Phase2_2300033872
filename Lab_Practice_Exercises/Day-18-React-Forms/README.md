# React Lab 05: Forms and Validation

## Objective

Build a Student Registration Form with a controlled version and an uncontrolled version.

## Concepts covered

- Controlled inputs backed by `useState`.
- Uncontrolled inputs read with `useRef` and `FormData`.
- Required fields, email validation, roll-number pattern, department, and gender.
- Field-level validation messages and submitted student details.

## Requirements and run

Use Node.js 22.12+ and npm. From this folder run `npm install`, then `npm run dev`. Open the Vite URL. Try an invalid email, a roll number that does not begin with `WTN`, and an empty department. Submit valid data to see the student summary.

Run `npm run build` and `npm run lint` to verify the app.

## Expected output

The controlled form shows validation messages and renders a submitted student summary. The uncontrolled form reads its DOM values when submitted and displays the name and roll number. Browser native checks also prevent missing fields and invalid email formats.

## Verification

Independent Vite 8.4.6 React project. `npm run build` and `npm run lint` both passed. A genuine screenshot of both forms is in `screenshots/react-lab-05.png`.

## Problem Statement

Form fields need controlled values, validation, and clear feedback before submission.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint.

## Implementation Details

- Controlled inputs backed by `useState`.
- Uncontrolled inputs read with `useRef` and `FormData`.
- Required fields, email validation, roll-number pattern, department, and gender.
- Field-level validation messages and submitted student details.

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

[react-lab-05.png](screenshots/react-lab-05.png)

## Learning Outcomes

- Controlled inputs backed by `useState`.
- Uncontrolled inputs read with `useRef` and `FormData`.
- Required fields, email validation, roll-number pattern, department, and gender.
- Field-level validation messages and submitted student details.
