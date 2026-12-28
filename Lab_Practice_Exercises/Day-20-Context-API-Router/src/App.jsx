import { Link, Navigate, NavLink, Outlet, Route, Routes } from 'react-router'
import { AuthProvider } from './context/AuthContext.jsx'
import { useAuth } from './context/useAuth.js'
import ProtectedRoute from './components/ProtectedRoute.jsx'
import About from './pages/About.jsx'
import Courses from './pages/Courses.jsx'
import Home from './pages/Home.jsx'
import Login from './pages/Login.jsx'
import Students from './pages/Students.jsx'
import './App.css'

function Layout() {
  const { user, logout } = useAuth()
  return <><header className="site-header"><Link className="brand" to="/">WTN Student Portal</Link><nav aria-label="Main navigation"><NavLink to="/">Home</NavLink><NavLink to="/students">Students</NavLink><NavLink to="/courses">Courses</NavLink><NavLink to="/about">About</NavLink></nav><div className="account">{user ? <><span>{user.name}</span><button className="text-button" onClick={logout}>Sign out</button></> : <Link to="/login">Sign in</Link>}</div></header><main className="main-content"><Outlet /></main><footer>React Lab 07 · Context API and Router</footer></>
}

function App() {
  return <AuthProvider><Routes><Route element={<Layout />}><Route index element={<Home />} /><Route path="courses" element={<Courses />} /><Route path="about" element={<About />} /><Route path="login" element={<Login />} /><Route path="students" element={<ProtectedRoute><Students /></ProtectedRoute>} /><Route path="*" element={<Navigate to="/" replace />} /></Route></Routes></AuthProvider>
}

export default App
