# React Lab 04: Events, Refs, and Lifecycle

## Objective

Handle clicks, input changes, and form submission; use a ref to focus and read a DOM input; demonstrate class lifecycle methods and equivalent `useEffect` setup/cleanup.

## Concepts covered

- `onClick`, `onChange`, and `onSubmit`.
- Controlled input state and `useRef` DOM access.
- `componentDidMount`, `componentDidUpdate`, and `componentWillUnmount`.
- `useEffect` setup and cleanup for a functional component.

## Requirements and run

Use Node.js 22.12+ and npm. From this folder run `npm install`, then `npm run dev`. Open the Vite URL and browser developer console. Click Focus input, type and submit a name, then update the text and unmount/remount the lifecycle demos to see logs.

Run `npm run build` to verify the production bundle.

## Expected output

The controlled value updates while typing. Submit reads the current DOM value through the ref and displays it. Lifecycle logs show mount, prop changes, effect cleanup/setup, and unmount.

## Verification

Verified on 29 Dec 2026 with Node.js 22.19.0 and npm 10.9.3. `npm run build` and `npm run lint` succeeded; no automated test script is defined. Started Vite on port 5177; `/` and `/src/App.jsx` returned HTTP 200. Reviewed the event/ref handlers and lifecycle demo implementation; the existing screenshot shows the input, submit, focus, and mount/unmount controls. No source or screenshot files were changed.
## Problem Statement

The React page needs event handling and element refs while demonstrating component lifecycle behavior.

## Technologies Used

JavaScript; React; Vite; Node.js; npm; Oxlint.

## Implementation Details

- `onClick`, `onChange`, and `onSubmit`.
- Controlled input state and `useRef` DOM access.
- `componentDidMount`, `componentDidUpdate`, and `componentWillUnmount`.
- `useEffect` setup and cleanup for a functional component.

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

[react-lab-04.png](screenshots/react-lab-04.png)

## Learning Outcomes

- `onClick`, `onChange`, and `onSubmit`.
- Controlled input state and `useRef` DOM access.
- `componentDidMount`, `componentDidUpdate`, and `componentWillUnmount`.
- `useEffect` setup and cleanup for a functional component.
