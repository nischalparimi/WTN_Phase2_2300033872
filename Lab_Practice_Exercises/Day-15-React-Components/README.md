# React Lab 02: Components and JSX

## Objective

Compose a student directory from Header, Footer, StudentList, StudentCard, and StudentDetails components. Display five student records.

## Concepts covered

- Function components and JSX.
- Parent-to-child props.
- Component composition and list rendering with stable keys.
- Semantic HTML and reusable presentation.

## Requirements and run

Use Node.js 22.12+ and npm. From this folder run:

```powershell
npm install
npm run dev
```

Open the local address printed by Vite. The page displays five records with department, email, and marks. Run `npm run build` to create the production bundle.

## Component map

`App` supplies the records to `StudentList`; `StudentList` maps each record to a `StudentCard`; each card delegates its fields to `StudentDetails`. `Header` and `Footer` frame the page.

## Verification

Scaffolded as an independent Vite React project. `npm run build` succeeded with Vite 8.4.6. A genuine browser screenshot showing all five cards is in `screenshots/react-lab-02.png`. The official Vite setup guide is at [vite.dev/guide](https://vite.dev/guide/).
