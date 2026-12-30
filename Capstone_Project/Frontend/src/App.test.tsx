import { cleanup, fireEvent, render, screen, waitFor } from '@testing-library/react'
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest'
import { MemoryRouter } from 'react-router-dom'
import App from './App'
import { AuthProvider } from './AuthContext'

const apiMock = vi.hoisted(() => ({ get: vi.fn(), post: vi.fn(), put: vi.fn(), delete: vi.fn(), patch: vi.fn(), setAccessToken: vi.fn(), defaults: { baseURL: '' } }))
vi.mock('./api', () => ({ api: apiMock, setAccessToken: apiMock.setAccessToken, messageOf: () => 'Request failed in test.' }))

const customerSession = { accessToken: 'test-access-token', expiresIn: 600, user: { id: 18, email: 'customer@example.test', fullName: 'Customer Example', roles: ['CUSTOMER'], createdAt: '2026-01-01T00:00:00Z' } }
const farmerSession = { accessToken: 'test-access-token', expiresIn: 600, user: { id: 19, email: 'farmer@example.test', fullName: 'Farmer Example', roles: ['FARMER'], createdAt: '2026-01-01T00:00:00Z' } }
const adminSession = { accessToken: 'test-access-token', expiresIn: 600, user: { id: 1, email: 'admin@example.test', fullName: 'Marketplace Admin', roles: ['ADMIN'], createdAt: '2026-01-01T00:00:00Z' } }

function renderAt(path: string) {
  return render(<MemoryRouter initialEntries={[path]}><AuthProvider><App /></AuthProvider></MemoryRouter>)
}

beforeEach(() => { vi.clearAllMocks(); apiMock.post.mockImplementation((path: string) => path === '/api/auth/refresh' ? Promise.reject(new Error('No browser session')) : Promise.resolve({ data: {} })) })
afterEach(() => { cleanup(); localStorage.clear(); vi.restoreAllMocks() })

describe('marketplace entry and access', () => {
  it('shows the public landing page without an account', () => {
    renderAt('/')
    expect(screen.getByRole('heading', { name: /better food starts/i })).toBeInTheDocument()
    expect(screen.getByRole('link', { name: /explore the harvest/i })).toHaveAttribute('href', '/marketplace')
  })

  it('requires sign-in before opening a customer cart', async () => {
    renderAt('/cart')
    expect(await screen.findByRole('heading', { name: /welcome back/i })).toBeInTheDocument()
  })

  it('offers only customer and farmer public registration roles', () => {
    renderAt('/register')
    const roleSelect = screen.getByLabelText('I’m here as')
    expect(roleSelect).toHaveValue('CUSTOMER')
    expect(screen.queryByRole('option', { name: 'Admin' })).not.toBeInTheDocument()
  })

  it('moves a customer from cart to sandbox checkout and submits the selected outcome', async () => {
    apiMock.post.mockImplementation((path: string) => path === '/api/auth/refresh' ? Promise.resolve({ data: customerSession }) : Promise.resolve({ data: { id: 702 } }))
    const cart = { items: [{ productId: 41, productName: 'Heirloom tomatoes', unitPrice: 90, quantity: 2, lineTotal: 180 }], total: 180 }
    apiMock.get.mockImplementation((path: string) => {
      if (path === '/api/cart') return Promise.resolve({ data: cart })
      if (path === '/api/orders/702') return Promise.resolve({ data: { id: 702, userId: 18, status: 'WAITING_PAYMENT', total: 180, sandboxOutcome: 'FAILURE', items: [], history: [], createdAt: '2026-01-01T00:00:00Z', updatedAt: '2026-01-01T00:00:00Z' } })
      return Promise.reject(new Error('Payment is still processing'))
    })
    renderAt('/cart')
    expect(localStorage.getItem('agri-session')).toBeNull()
    fireEvent.click(await screen.findByRole('link', { name: /continue to sandbox checkout/i }))
    expect(await screen.findByRole('heading', { name: 'Checkout' })).toBeInTheDocument()
    fireEvent.change(screen.getByLabelText('Simulated outcome'), { target: { value: 'FAILURE' } })
    fireEvent.click(screen.getByRole('button', { name: /place sandbox order/i }))
    await waitFor(() => expect(apiMock.post).toHaveBeenCalledWith('/api/orders/checkout', { sandboxOutcome: 'FAILURE' }))
    expect(await screen.findByRole('heading', { name: 'Order tracking' })).toBeInTheDocument()
  })

  it('lets a farmer save a farm profile using the existing profile API', async () => {
    apiMock.post.mockImplementation((path: string) => path === '/api/auth/refresh' ? Promise.resolve({ data: farmerSession }) : Promise.resolve({ data: {} }))
    apiMock.get.mockResolvedValue({ data: { id: 91, userId: 19, farmName: 'Riverbend Farm', location: 'Nashik', address: 'Farm Road', contact: '9876543210', description: 'Seasonal vegetables' } })
    apiMock.put.mockResolvedValue({ data: { id: 91, userId: 19, farmName: 'Riverbend Organic Farm' } })
    renderAt('/profile')
    const farmName = await screen.findByLabelText('Farm name')
    fireEvent.change(farmName, { target: { value: 'Riverbend Organic Farm' } })
    fireEvent.click(screen.getByRole('button', { name: /save farm profile/i }))
    await waitFor(() => expect(apiMock.put).toHaveBeenCalledWith('/api/farmers/91', expect.objectContaining({ farmName: 'Riverbend Organic Farm' })))
  })

  it('lets an Admin remove a farmer profile through the existing profile API', async () => {
    apiMock.post.mockImplementation((path: string) => path === '/api/auth/refresh' ? Promise.resolve({ data: adminSession }) : Promise.resolve({ data: {} }))
    apiMock.get.mockResolvedValue({ data: [{ id: 91, userId: 19, farmName: 'Riverbend Farm', location: 'Nashik', address: 'Farm Road', contact: '9876543210', description: '' }] })
    apiMock.delete.mockResolvedValue({ data: null })
    vi.spyOn(window, 'confirm').mockReturnValue(true)
    renderAt('/farmers')
    fireEvent.click(await screen.findByRole('button', { name: /remove profile/i }))
    await waitFor(() => expect(apiMock.delete).toHaveBeenCalledWith('/api/farmers/91'))
  })
})
