const students = [{ id: 1, name: 'Asha Rao', department: 'Computer Science' }, { id: 2, name: 'Rahul Das', department: 'Information Technology' }]
function Students() { return <section className="page-card"><p className="eyebrow">Protected page</p><h1>Student dashboard</h1><p>Only signed-in students can see this route.</p><ul>{students.map((student) => <li key={student.id}><strong>{student.name}</strong><span>{student.department}</span></li>)}</ul></section> }
export default Students
