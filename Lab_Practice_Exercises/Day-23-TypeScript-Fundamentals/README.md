# TypeScript and Angular Lab 01: TypeScript Fundamentals

## Objective

Practice TypeScript values and types, arrays, functions, loops, conditions, classes, constructors, inheritance, and interfaces with a student example.

## Requirements

- Node.js 22.12+ and npm.
- TypeScript is installed as a local development dependency.

## Install, build, and run

```powershell
npm install
npm run build
npm start
```

## Concepts shown

- `Learner` interface describes a student's public shape.
- `Student` implements the interface and computes a Pass/Fail result.
- `ScholarshipStudent` extends Student and overrides `describe`.
- A typed array stores Student objects.
- A function calculates the average; a loop and condition report high scorers.

## Expected output

The program describes three students, marks students with 80 or more as high scorers, and prints the class average.

## Verification

Run `npm run build` for strict TypeScript type checking, then `npm start` to execute the compiled JavaScript. Keep the generated terminal output with your lab notes; no terminal image is claimed as a screenshot.

## Verification evidence

`npm run build` and `npm start` completed successfully. The terminal output is saved in `screenshots/day-23-build-and-run.txt`, with a browser capture at day-23-build-and-run.png.

## Problem Statement

A student example needs typed contracts and classes to demonstrate TypeScript fundamentals in an executable program.

## Technologies Used

TypeScript; Node.js; npm; TypeScript compiler.

## Implementation Details

- `Learner` interface describes a student's public shape.
- `Student` implements the interface and computes a Pass/Fail result.
- `ScholarshipStudent` extends Student and overrides `describe`.
- A typed array stores Student objects.
- A function calculates the average; a loop and condition report high scorers.

## Project Structure

- package.json
- package-lock.json
- src/
- tsconfig.json

## Steps to Execute

Use the existing run/setup sections in this order: [Install, build, and run](#install-build-and-run). They retain the complete commands, configuration, and port notes.

## Screenshots

[day-23-build-and-run.png](screenshots/day-23-build-and-run.png)

## Learning Outcomes


- Use interfaces to define object contracts.
- Implement and extend classes, including a method override.
- Type arrays and functions and calculate an aggregate from typed records.
- Compile TypeScript before running the generated JavaScript.
