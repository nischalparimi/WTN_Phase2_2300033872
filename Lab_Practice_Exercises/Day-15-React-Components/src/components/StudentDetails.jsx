function StudentDetails({ department, email, marks }) {
  return (
    <dl className="student-details">
      <div><dt>Department</dt><dd>{department}</dd></div>
      <div><dt>Email</dt><dd>{email}</dd></div>
      <div><dt>Marks</dt><dd>{marks}</dd></div>
    </dl>
  )
}

export default StudentDetails
