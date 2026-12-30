import type { Role, User } from './types'
export function isRole(user: User | null, role: Role): boolean { return Boolean(user?.roles.includes(role)) }
export function defaultPath(): string { return '/dashboard' }
