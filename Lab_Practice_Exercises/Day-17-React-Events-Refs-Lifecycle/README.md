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

Independent Vite 8.4.6 React project. `npm run build` and `npm run lint` both passed. A genuine browser screenshot of the focus button, form, lifecycle toggle, and initial output is in `screenshots/react-lab-04.png`.
