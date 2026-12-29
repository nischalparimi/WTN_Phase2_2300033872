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

This is an independent Vite 8.4.6 project. `npm run build` and `npm run lint` both succeeded. A genuine browser screenshot of the three demos and their initial computed values is in `screenshots/react-lab-03.png`.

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
