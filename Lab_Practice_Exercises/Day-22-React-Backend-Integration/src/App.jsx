import { useCallback, useEffect, useMemo, useState } from 'react'
import './App.css'

const API_BASE = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8090'
const emptyForm = { studentName: '', department: '', email: '', marks: '' }

async function apiRequest(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    ...options,
    headers: { ...(options.body ? { 'Content-Type': 'application/json' } : {}), ...options.headers },
  })
  if (!response.ok) {
    const body = await response.text()
    throw new Error(`Request failed (${response.status})${body ? `: ${body}` : ''}`)
  }
  return response.status === 204 ? null : response.json()
}

function App() {
  const [students, setStudents] = useState([])
  const [loading, setLoading] = useState(true)
  const [saving, setSaving] = useState(false)
  const [error, setError] = useState('')
  const [query, setQuery] = useState('')
  const [form, setForm] = useState(emptyForm)
  const [editingId, setEditingId] = useState(null)

  const loadStudents = useCallback(async () => {
    setLoading(true)
    setError('')
    try { setStudents(await apiRequest('/students')) }
    catch (requestError) { setError(`Could not load students. ${requestError.message}`) }
    finally { setLoading(false) }
  }, [])

  useEffect(() => {
    let active = true
    apiRequest('/students')
      .then((records) => { if (active) setStudents(records) })
      .catch((requestError) => { if (active) setError(`Could not load students. ${requestError.message}`) })
      .finally(() => { if (active) setLoading(false) })
    return () => { active = false }
  }, [])

  const visibleStudents = useMemo(() => students.filter((student) => `${student.studentName} ${student.email} ${student.department}`.toLowerCase().includes(query.trim().toLowerCase())), [students, query])

  function handleChange(event) {
    const { name, value } = event.target
    setForm((current) => ({ ...current, [name]: value }))
  }

  function beginEdit(student) {
    setEditingId(student.studentId)
    setForm({ studentName: student.studentName, department: student.department, email: student.email, marks: String(student.marks) })
    setError('')
  }

  function cancelEdit() {
    setEditingId(null)
    setForm(emptyForm)
  }

  async function handleSubmit(event) {
    event.preventDefault()
    setSaving(true)
    setError('')
    const payload = { ...form, marks: Number(form.marks) }
    try {
      if (editingId) await apiRequest(`/students/${editingId}`, { method: 'PUT', body: JSON.stringify(payload) })
      else await apiRequest('/students', { method: 'POST', body: JSON.stringify(payload) })
      cancelEdit()
      await loadStudents()
    } catch (requestError) { setError(requestError.message) }
    finally { setSaving(false) }
  }

  async function removeStudent(id) {
    setError('')
    try { await apiRequest(`/students/${id}`, { method: 'DELETE' }); setStudents((current) => current.filter((student) => student.studentId !== id)) }
    catch (requestError) { setError(requestError.message) }
  }

  return (
    <main className="page-shell">
      <header className="page-heading"><p className="eyebrow">React Lab 09 · Backend Integration</p><h1>Student management</h1><p>React fetches records from the Lab 01 Spring Boot API at <code>{API_BASE}</code>.</p></header>
      {error && <p className="error-banner" role="alert">{error}</p>}
      <div className="workspace-grid">
        <section className="panel form-panel"><h2>{editingId ? `Update student ${editingId}` : 'Register student'}</h2><form onSubmit={handleSubmit}>
          <label>Student name<input name="studentName" value={form.studentName} onChange={handleChange} required /></label>
          <label>Department<input name="department" value={form.department} onChange={handleChange} required /></label>
          <label>Email<input name="email" type="email" value={form.email} onChange={handleChange} required /></label>
          <label>Marks<input name="marks" type="number" min="0" max="100" value={form.marks} onChange={handleChange} required /></label>
          <div className="form-actions"><button disabled={saving}>{saving ? 'Saving…' : editingId ? 'Save changes' : 'Create student'}</button>{editingId && <button type="button" className="secondary-button" onClick={cancelEdit}>Cancel</button>}</div>
        </form></section>
        <section className="panel list-panel"><div className="list-heading"><div><h2>Student list</h2><p>{students.length} records from Spring Boot</p></div><button className="secondary-button" onClick={loadStudents} disabled={loading}>{loading ? 'Loading…' : 'Refresh'}</button></div>
          <label className="search-label">Search students<input value={query} onChange={(event) => setQuery(event.target.value)} placeholder="Name, department, or email" /></label>
          {loading ? <p className="state-message" role="status">Loading students…</p> : visibleStudents.length ? <div className="student-list">{visibleStudents.map((student) => <article className="student-row" key={student.studentId}><div><h3>{student.studentName}</h3><p>{student.department} · {student.email} · {student.marks} marks</p></div><div className="row-actions"><button className="secondary-button" onClick={() => beginEdit(student)}>Edit</button><button className="delete-button" onClick={() => removeStudent(student.studentId)}>Delete</button></div></article>)}</div> : <p className="state-message">{students.length ? 'No students match this search.' : 'No student records yet.'}</p>}
        </section>
      </div>
    </main>
  )
}

export default App
