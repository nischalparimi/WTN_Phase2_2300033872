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
