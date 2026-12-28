import { Navigate, useLocation } from 'react-router'
import { useAuth } from '../context/useAuth.js'

function ProtectedRoute({ children }) {
  const { isAuthenticated } = useAuth()
  const location = useLocation()
  return isAuthenticated ? children : <Navigate to="/login" replace state={{ from: location.pathname }} />
}

export default ProtectedRoute
