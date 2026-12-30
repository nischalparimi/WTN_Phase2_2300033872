import { describe, expect, it } from 'vitest'
import { defaultPath, isRole } from './auth'
import type { User } from './types'

const farmer: User = { id: 7, email: 'grower@example.test', fullName: 'Asha Grower', roles: ['FARMER'], createdAt: '2026-01-01T00:00:00Z' }

describe('role-aware navigation helpers', () => {
  it('recognizes only roles carried by the authenticated account', () => {
    expect(isRole(farmer, 'FARMER')).toBe(true)
    expect(isRole(farmer, 'ADMIN')).toBe(false)
    expect(isRole(null, 'CUSTOMER')).toBe(false)
  })

  it('sends authenticated roles to the shared data-backed dashboard', () => {
    expect(defaultPath()).toBe('/dashboard')
  })
})
