import StudentDetails from './StudentDetails.jsx'

function StudentCard({ student }) {
  return (
    <article className="student-card">
      <div className="card-heading"><span className="student-number">{String(student.id).padStart(2, '0')}</span><h2>{student.name}</h2></div>
      <StudentDetails department={student.department} email={student.email} marks={student.marks} />
    </article>
  )
}

export default StudentCard
