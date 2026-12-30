import axios, { type AxiosError, type InternalAxiosRequestConfig } from 'axios'

export const api = axios.create({ baseURL: import.meta.env.VITE_API_BASE_URL || '', headers: { 'Content-Type': 'application/json' }, withCredentials: true })
let accessToken: string | null = null
let renewing: Promise<string | null> | null = null

export function setAccessToken(token: string | null) { accessToken = token }
api.interceptors.request.use((config) => { if (accessToken) config.headers.Authorization = `Bearer ${accessToken}`; return config })
api.interceptors.response.use((response) => response, async (error: AxiosError) => {
  const original = error.config as (InternalAxiosRequestConfig & { _retried?: boolean }) | undefined
  if (error.response?.status === 401 && original && !original._retried && !original.url?.includes('/api/auth/')) {
    original._retried = true
    renewing ??= api.post('/api/auth/refresh', {}).then(({ data }) => { setAccessToken(data.accessToken as string); window.dispatchEvent(new CustomEvent('session-refreshed', { detail: data })); return data.accessToken as string }).catch(() => { setAccessToken(null); window.dispatchEvent(new Event('session-expired')); return null }).finally(() => { renewing = null })
    const token = await renewing
    if (token) { original.headers.Authorization = `Bearer ${token}`; return api(original) }
  }
  throw error
})
export function messageOf(error: unknown): string {
  const e = error as AxiosError<{ message?: string; detail?: string; errors?: Record<string, string> }>
  const body = e.response?.data
  if (body?.message) return body.message
  if (body?.detail) return body.detail
  if (body?.errors) return Object.values(body.errors).join(' ')
  return e.response ? `Request failed (${e.response.status}).` : 'Could not reach the marketplace API. Check the Gateway and try again.'
}
