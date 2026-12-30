export type Role = 'FARMER' | 'CUSTOMER' | 'ADMIN'
export interface User { id: number; email: string; fullName: string; roles: Role[]; createdAt: string }
export interface Session { accessToken: string; expiresIn: number; user: User }
export interface Category { id: number; name: string; description?: string }
export interface Product { id: number; farmerId: number; categoryId: number; categoryName: string; name: string; description: string; price: number; unit: string; sku: string; hasImage: boolean; imageMediaType?: string }
export interface ProductPage { content: Product[]; number: number; size: number; totalElements: number; totalPages: number; first: boolean; last: boolean }
export interface FarmerProfile { id: number; userId: number; farmName: string; location: string; address: string; contact: string; description: string }
export interface Stock { productId: number; ownerUserId: number; quantityOnHand: number; reservedQuantity: number; available: number; lowStockThreshold: number }
export interface CartLine { productId: number; productName: string; unitPrice: number; quantity: number; lineTotal: number }
export interface Cart { items: CartLine[]; total: number }
export interface OrderLine { productId: number; farmerId: number; productName: string; quantity: number; unitPrice: number; lineTotal: number }
export interface Order { id: number; userId: number; status: string; total: number; sandboxOutcome: string; items: OrderLine[]; history: { status: string; detail: string; occurredAt: string }[]; createdAt: string; updatedAt: string }
export interface Payment { id: number; orderId: number; status: string; amount: number; sandboxReference: string; createdAt: string }
export interface Notice { id: number; type: string; message: string; orderId?: number; productId?: number; read: boolean; createdAt: string }
