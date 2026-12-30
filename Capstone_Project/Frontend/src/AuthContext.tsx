import { createContext, useCallback, useContext, useEffect, useMemo, useState, type ReactNode } from 'react'
import { api, setAccessToken } from './api'
import type { Session, User } from './types'

interface AuthValue { user: User | null; token: string | null; ready: boolean; accept: (session: Session) => void; signOut: () => Promise<void> }
const AuthContext = createContext<AuthValue | null>(null)
let initialRefresh: Promise<Session | null> | null = null

export function AuthProvider({ children }: { children: ReactNode }) {
  const [session, setSession] = useState<Session | null>(null)
  const [ready, setReady] = useState(false)
  const accept = useCallback((next: Session) => { setAccessToken(next.accessToken); setSession(next) }, [])
  const signOut = useCallback(async () => {
    try { await api.post('/api/auth/logout', {}) } catch { /* local sign-out still completes */ }
    setAccessToken(null)
    setSession(null)
  }, [])
  useEffect(() => {
    let active = true
    initialRefresh ??= api.post('/api/auth/refresh', {}).then(({ data }) => data as Session).catch(() => null).finally(() => { initialRefresh = null })
    initialRefresh.then((data) => { if (active) { if (data) accept(data); else { setAccessToken(null); setSession(null) } } }).finally(() => { if (active) setReady(true) })
    const refreshed = (event: Event) => { const data = (event as CustomEvent<Session>).detail; if (data) accept(data) }
    const expired = () => { setAccessToken(null); setSession(null) }
    window.addEventListener('session-refreshed', refreshed)
    window.addEventListener('session-expired', expired)
    return () => { active = false; window.removeEventListener('session-refreshed', refreshed); window.removeEventListener('session-expired', expired) }
  }, [accept])
  const value = useMemo<AuthValue>(() => ({ user: session?.user ?? null, token: session?.accessToken ?? null, ready, accept, signOut }), [session, ready, accept, signOut])
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}
export function useAuth() { const value = useContext(AuthContext); if (!value) throw new Error('useAuth must be inside AuthProvider'); return value }
