import { useState } from 'react'
import { useLocation, useNavigate } from 'react-router'
import { useAuth } from '../context/useAuth.js'

function Login() {
  const [name, setName] = useState('')
  const { login } = useAuth()
  const navigate = useNavigate()
  const location = useLocation()
  function submit(event) {
    event.preventDefault()
    login(name)
    navigate(location.state?.from ?? '/students', { replace: true })
  }
  return <section className="page-card login-card"><p className="eyebrow">Demo authentication</p><h1>Sign in</h1><p>Enter any name to set the local demo auth context.</p><form onSubmit={submit}><label htmlFor="login-name">Student name</label><input id="login-name" value={name} onChange={(event) => setName(event.target.value)} placeholder="Asha Rao" /><button>Sign in</button></form></section>
}

export default Login
