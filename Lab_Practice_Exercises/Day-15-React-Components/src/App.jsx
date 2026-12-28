import Header from './components/Header.jsx'
import Footer from './components/Footer.jsx'
import StudentList from './components/StudentList.jsx'
import './App.css'

const students = [
  { id: 1, name: 'Asha Rao', department: 'Computer Science', email: 'asha@example.com', marks: 88 },
  { id: 2, name: 'Rahul Das', department: 'Information Technology', email: 'rahul@example.com', marks: 76 },
  { id: 3, name: 'Meera Shah', department: 'Electronics', email: 'meera@example.com', marks: 91 },
  { id: 4, name: 'Dev Patel', department: 'Computer Science', email: 'dev@example.com', marks: 84 },
  { id: 5, name: 'Isha Nair', department: 'Mechanical', email: 'isha@example.com', marks: 79 },
]

function App() {
  return (
    <div className="app-shell">
      <Header title="Student Directory" />
      <main>
        <section className="intro">
          <p className="eyebrow">React Lab 02 · Components and JSX</p>
          <h1>Meet the students</h1>
          <p>Five records rendered with reusable components and JSX.</p>
        </section>
        <StudentList students={students} />
      </main>
      <Footer count={students.length} />
    </div>
  )
}

export default App
