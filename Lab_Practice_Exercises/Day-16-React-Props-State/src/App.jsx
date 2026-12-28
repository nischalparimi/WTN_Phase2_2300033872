import Counter from './components/Counter.jsx'
import MarksCalculator from './components/MarksCalculator.jsx'
import StudentSearch from './components/StudentSearch.jsx'
import './App.css'

const students = [
  { id: 1, name: 'Asha Rao', department: 'Computer Science', marks: 88 },
  { id: 2, name: 'Rahul Das', department: 'Information Technology', marks: 76 },
  { id: 3, name: 'Meera Shah', department: 'Electronics', marks: 91 },
  { id: 4, name: 'Dev Patel', department: 'Computer Science', marks: 84 },
  { id: 5, name: 'Isha Nair', department: 'Mechanical', marks: 39 },
]

function App() {
  return (
    <main className="page-shell">
      <header className="page-heading"><p className="eyebrow">React Lab 03 · Props and State</p><h1>Student workspace</h1><p>Reusable props and interactive state in one small app.</p></header>
      <div className="demo-grid">
        <section className="panel"><h2>Counter</h2><Counter /></section>
        <section className="panel"><h2>Marks calculator</h2><MarksCalculator initialMarks={[88, 76, 91]} /></section>
      </div>
      <StudentSearch students={students} />
    </main>
  )
}

export default App
