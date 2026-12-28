import { useState } from 'react'
import StudentCard from './StudentCard.jsx'

function StudentSearch({ students }) {
  const [query, setQuery] = useState('')
  const matches = students.filter(({ name }) => name.toLowerCase().includes(query.trim().toLowerCase()))
  return <section className="panel search-panel"><h2>Find a student</h2><label htmlFor="student-query">Search by name<input id="student-query" value={query} onChange={(event) => setQuery(event.target.value)} placeholder="Try Meera" /></label><p className="result-count" aria-live="polite">{matches.length} student{matches.length === 1 ? '' : 's'} found</p><div className="student-results">{matches.map((student) => <StudentCard key={student.id} {...student} />)}</div></section>
}

export default StudentSearch
