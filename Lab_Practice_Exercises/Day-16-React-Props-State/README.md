# React Lab 03: Props and State

## Objective

Practice passing student data as props and managing interactive values with `useState`.

## Concepts covered

- Props in `StudentCard` and `MarksCalculator`.
- `useState` for a counter, editable marks, and student search.
- Derived totals and averages.
- Filtering a list from controlled input.

## Requirements and run

Use Node.js 22.12+ and npm. In this folder run `npm install`, then `npm run dev`. Open the Vite URL. Run `npm run build` for a production bundle.

The counter supports increase, decrease, and reset. Edit three marks to see the total, average, and Pass/Fail result (40% average threshold). Search student names to filter the cards.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. `npm run build` and `npm run lint` succeeded; no automated test script is defined. Started Vite on port 5176; `/` and `/src/App.jsx` returned HTTP 200. Reviewed the component implementation and screenshot showing the counter, marks calculator, and student search state. No source or screenshot files were changed.
## Problem Statement

The UI needs parent-supplied component data and local state that changes in response to user actions.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint.

## Implementation Details

- Props in `StudentCard` and `MarksCalculator`.
- `useState` for a counter, editable marks, and student search.
- Derived totals and averages.
- Filtering a list from controlled input.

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

The rendered values reflect the props and state interactions implemented in the app.

## Screenshots

[react-lab-03.png](screenshots/react-lab-03.png)

## Learning Outcomes

- Props in `StudentCard` and `MarksCalculator`.
- `useState` for a counter, editable marks, and student search.
- Derived totals and averages.
- Filtering a list from controlled input.
