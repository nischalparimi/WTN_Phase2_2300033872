function Welcome({ name, department, email }) {
  return (
    <section className="welcome-card" aria-labelledby="welcome-title">
      <h1 id="welcome-title">Welcome, {name}!</h1>
      <p>Your React practice workspace is ready.</p>
      <dl className="student-details">
        <div><dt>Student name</dt><dd>{name}</dd></div>
        <div><dt>Department</dt><dd>{department}</dd></div>
        <div><dt>Email</dt><dd>{email}</dd></div>
      </dl>
    </section>
  )
}

export default Welcome
