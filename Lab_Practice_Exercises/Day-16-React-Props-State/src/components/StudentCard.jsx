function StudentCard({ name, department, marks }) {
  return <article className="student-card"><h3>{name}</h3><p>{department}</p><span>{marks} marks</span></article>
}

export default StudentCard
