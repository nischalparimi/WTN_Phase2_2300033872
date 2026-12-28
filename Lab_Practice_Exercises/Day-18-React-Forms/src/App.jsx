import { useRef, useState } from 'react'
import './App.css'

const emptyStudent = { name: '', rollNumber: '', email: '', department: '', gender: '' }

function App() {
  const [student, setStudent] = useState(emptyStudent)
  const [errors, setErrors] = useState({})
  const [submitted, setSubmitted] = useState(null)
  const [uncontrolledResult, setUncontrolledResult] = useState('')
  const uncontrolledForm = useRef(null)

  function validate(values) {
    const nextErrors = {}
    if (!values.name.trim()) nextErrors.name = 'Enter the student name.'
    if (!/^WTN\d{3,8}$/i.test(values.rollNumber.trim())) nextErrors.rollNumber = 'Use WTN followed by 3 to 8 digits.'
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(values.email.trim())) nextErrors.email = 'Enter a valid email address.'
    if (!values.department) nextErrors.department = 'Choose a department.'
    if (!values.gender) nextErrors.gender = 'Choose a gender option.'
    return nextErrors
  }

  function handleChange(event) {
    const { name, value } = event.target
    setStudent((current) => ({ ...current, [name]: value }))
    setErrors((current) => ({ ...current, [name]: '' }))
  }

  function handleControlledSubmit(event) {
    event.preventDefault()
    const nextErrors = validate(student)
    setErrors(nextErrors)
    if (Object.keys(nextErrors).length === 0) setSubmitted({ ...student })
  }

  function handleUncontrolledSubmit(event) {
    event.preventDefault()
    const formData = new FormData(uncontrolledForm.current)
    const values = Object.fromEntries(formData.entries())
    const nextErrors = validate(values)
    if (Object.keys(nextErrors).length) {
      setUncontrolledResult(Object.values(nextErrors).join(' '))
      return
    }
    setUncontrolledResult(`${values.name} (${values.rollNumber}) submitted from the uncontrolled form.`)
  }

  return (
    <main className="page-shell">
      <header><p className="eyebrow">React Lab 05 · Forms and Validation</p><h1>Student registration</h1><p>Compare controlled state with values read from an uncontrolled form.</p></header>
      <div className="forms-grid">
        <section className="panel">
          <h2>Controlled form</h2>
          <form onSubmit={handleControlledSubmit} noValidate>
            <label>Student name<input name="name" value={student.name} onChange={handleChange} autoComplete="name" />{errors.name && <small role="alert">{errors.name}</small>}</label>
            <label>Roll number<input name="rollNumber" value={student.rollNumber} onChange={handleChange} placeholder="WTN1234" />{errors.rollNumber && <small role="alert">{errors.rollNumber}</small>}</label>
            <label>Email<input name="email" type="email" value={student.email} onChange={handleChange} autoComplete="email" />{errors.email && <small role="alert">{errors.email}</small>}</label>
            <label>Department<select name="department" value={student.department} onChange={handleChange}><option value="">Choose a department</option><option>Computer Science</option><option>Information Technology</option><option>Electronics</option></select>{errors.department && <small role="alert">{errors.department}</small>}</label>
            <fieldset><legend>Gender</legend><label className="radio-label"><input type="radio" name="gender" value="Female" checked={student.gender === 'Female'} onChange={handleChange} />Female</label><label className="radio-label"><input type="radio" name="gender" value="Male" checked={student.gender === 'Male'} onChange={handleChange} />Male</label><label className="radio-label"><input type="radio" name="gender" value="Prefer not to say" checked={student.gender === 'Prefer not to say'} onChange={handleChange} />Prefer not to say</label>{errors.gender && <small role="alert">{errors.gender}</small>}</fieldset>
            <button type="submit">Register student</button>
          </form>
          {submitted && <section className="submitted" aria-live="polite"><h3>Submitted student</h3><dl>{Object.entries(submitted).map(([key, value]) => <div key={key}><dt>{key}</dt><dd>{value}</dd></div>)}</dl></section>}
        </section>

        <section className="panel">
          <h2>Uncontrolled form</h2>
          <p className="helper">The form keeps its values in the DOM until submit. React reads them with a ref and FormData.</p>
          <form ref={uncontrolledForm} onSubmit={handleUncontrolledSubmit}>
            <label>Student name<input name="name" required /></label>
            <label>Roll number<input name="rollNumber" required pattern="WTN\d{3,8}" placeholder="WTN1234" /></label>
            <label>Email<input name="email" type="email" required /></label>
            <label>Department<select name="department" required defaultValue=""><option value="">Choose a department</option><option>Computer Science</option><option>Information Technology</option><option>Electronics</option></select></label>
            <fieldset><legend>Gender</legend><label className="radio-label"><input type="radio" name="gender" value="Female" required />Female</label><label className="radio-label"><input type="radio" name="gender" value="Male" />Male</label><label className="radio-label"><input type="radio" name="gender" value="Prefer not to say" />Prefer not to say</label></fieldset>
            <button type="submit">Read form values</button>
          </form>
          {uncontrolledResult && <p className="result" role="status">{uncontrolledResult}</p>}
        </section>
      </div>
    </main>
  )
}

export default App
