import { useEffect, useState } from 'react'
import './App.css'

const students = [{ id: 1, name: 'Asha Rao', department: 'Computer Science' }, { id: 2, name: 'Rahul Das', department: 'Information Technology' }]
const courses = [{ id: 1, name: 'Spring Boot', duration: '4 weeks' }, { id: 2, name: 'React Fundamentals', duration: '3 weeks' }]

function withLogger(WrappedComponent, label) {
  function LoggedComponent(props) {
    useEffect(() => { console.info(`${label} rendered`, props) })
    return <WrappedComponent {...props} />
  }
  LoggedComponent.displayName = `withLogger(${label})`
  return LoggedComponent
}

function StudentList({ items }) {
  return <ul>{items.map((student) => <li key={student.id}><strong>{student.name}</strong><span>{student.department}</span></li>)}</ul>
}

function CourseList({ items }) {
  return <ul>{items.map((course) => <li key={course.id}><strong>{course.name}</strong><span>{course.duration}</span></li>)}</ul>
}

const LoggedStudentList = withLogger(StudentList, 'StudentList')
const LoggedCourseList = withLogger(CourseList, 'CourseList')

function StudentSummary({ student }) {
  return <p><strong>{student.name}</strong> studies {student.department}. This is a normal component.</p>
}

function SearchBox({ items, render }) {
  const [query, setQuery] = useState('')
  const matches = items.filter((item) => item.name.toLowerCase().includes(query.trim().toLowerCase()))
  return <div className="search-box"><label>Search names<input value={query} onChange={(event) => setQuery(event.target.value)} placeholder="Type to filter" /></label>{render(matches)}</div>
}

function App() {
  return (
    <main className="page-shell">
      <header><p className="eyebrow">React Lab 06 · HOCs and Render Props</p><h1>Reuse behavior</h1><p>Compare a regular component, an HOC, and the render-props pattern.</p></header>
      <div className="demo-grid">
        <section className="panel"><h2>Normal component</h2><StudentSummary student={students[0]} /></section>
        <section className="panel"><h2>Higher-order component</h2><p><code>withLogger</code> adds render logging to both lists. Open the browser console.</p><h3>Students</h3><LoggedStudentList items={students} /><h3>Courses</h3><LoggedCourseList items={courses} /></section>
        <section className="panel"><h2>Render props</h2><p><code>SearchBox</code> owns the filter state and calls the provided <code>render</code> function.</p><SearchBox items={[...students, ...courses]} render={(matches) => <ul aria-live="polite">{matches.map((item) => <li key={`${item.id}-${item.name}`}><strong>{item.name}</strong><span>{item.department ?? item.duration}</span></li>)}</ul>} /></section>
      </div>
    </main>
  )
}

export default App
