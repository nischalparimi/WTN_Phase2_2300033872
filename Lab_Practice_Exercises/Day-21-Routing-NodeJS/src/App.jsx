import { BrowserRouter, Link, NavLink, Outlet, Route, Routes, useParams } from 'react-router'
import './App.css'

const students = [{ id: 1, name: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com' }, { id: 2, name: 'Rahul Das', department: 'Information Technology', email: 'rahul@example.com' }, { id: 3, name: 'Meera Shah', department: 'Electronics', email: 'meera@example.com' }]

function Shell() { return <><header className="site-header"><Link to="/">WTN Student Portal</Link><nav><NavLink to="/">Home</NavLink><NavLink to="/students">Students</NavLink><NavLink to="/server">Node server</NavLink></nav></header><main><Outlet /></main></> }
function Home() { return <section className="panel"><p className="eyebrow">React Lab 08 · Routing and Node.js</p><h1>Student navigator</h1><p>Open the students page to browse nested routes and dynamic student IDs.</p><Link className="button-link" to="/students">View students</Link></section> }
function StudentsLayout() { return <section className="panel"><p className="eyebrow">Nested student routes</p><h1>Students</h1><nav className="student-nav">{students.map((student) => <NavLink key={student.id} to={`/students/${student.id}`}>{student.name}</NavLink>)}</nav><Outlet /></section> }
function StudentIndex() { return <p>Select a student above to open a dynamic detail route.</p> }
function StudentDetail() { const { studentId } = useParams(); const student = students.find((item) => item.id === Number(studentId)); return student ? <article className="detail-card"><h2>{student.name}</h2><dl><div><dt>Department</dt><dd>{student.department}</dd></div><div><dt>Email</dt><dd>{student.email}</dd></div><div><dt>Route ID</dt><dd>{studentId}</dd></div></dl></article> : <p role="alert">Student not found.</p> }
function NodeGuide() { return <section className="panel"><p className="eyebrow">Node.js HTTP API</p><h1>Try the server</h1><p>Run `npm run server` in another terminal. The Node service listens on port 3001.</p><ul><li><a href="http://localhost:3001/students" target="_blank" rel="noreferrer">GET /students — JSON list</a></li><li><a href="http://localhost:3001/students/1" target="_blank" rel="noreferrer">GET /students/1 — dynamic student</a></li><li><a href="http://localhost:3001/students-stream" target="_blank" rel="noreferrer">GET /students-stream — JSON file stream</a></li></ul></section> }

function App() { return <BrowserRouter><Routes><Route element={<Shell />}><Route index element={<Home />} /><Route path="students" element={<StudentsLayout />}><Route index element={<StudentIndex />} /><Route path=":studentId" element={<StudentDetail />} /></Route><Route path="server" element={<NodeGuide />} /><Route path="*" element={<p>Page not found.</p>} /></Route></Routes></BrowserRouter> }
export default App
