import { useMemo, useState } from 'react'
import AuthContext from './AuthContextInstance.js'

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null)
  const value = useMemo(() => ({
    user,
    isAuthenticated: Boolean(user),
    login: (name) => setUser({ name: name.trim() || 'Student' }),
    logout: () => setUser(null),
  }), [user])

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}
