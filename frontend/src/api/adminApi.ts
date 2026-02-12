import apiClient from './client'

export interface DashboardData {
  totalCustomers: number
  activeSubscriptions: number
  pendingRequests: number
  totalRevenue: number
  recentActivities: Array<{
    type: string
    customer: string
    pack: string
    timestamp: string
  }>
}

export interface SubscriptionPack {
  id: number
  name: string
  description: string
  sku: string
  price: number
  validityMonths: number
  createdAt: string
  updatedAt: string | null
}

export interface Customer {
  id: number
  name: string
  email: string
  phone: string
  createdAt: string
  updatedAt: string | null
}

export interface Subscription {
  id: number
  customerId: number
  packId: number
  status: string
  packName: string
  packSku: string
  price: number
  validityMonths: number
  requestedAt: string
  approvedAt: string | null
  assignedAt: string | null
  expiresAt: string | null
  deactivatedAt: string | null
  createdAt: string
  updatedAt: string | null
}

export const adminApi = {
  getDashboard: async (): Promise<{ success: boolean; data: DashboardData }> => {
    const response = await apiClient.get('/v1/admin/dashboard')
    return response.data
  },

  getSubscriptionPacks: async (page = 1, limit = 10) => {
    const response = await apiClient.get('/v1/admin/subscription-packs', {
      params: { page, limit },
    })
    return response.data
  },

  createSubscriptionPack: async (data: {
    name: string
    description: string
    sku: string
    price: number
    validityMonths: number
  }) => {
    const response = await apiClient.post('/v1/admin/subscription-packs', data)
    return response.data
  },

  updateSubscriptionPack: async (id: number, data: Partial<SubscriptionPack>) => {
    const response = await apiClient.put(`/v1/admin/subscription-packs/${id}`, data)
    return response.data
  },

  deleteSubscriptionPack: async (id: number) => {
    const response = await apiClient.delete(`/v1/admin/subscription-packs/${id}`)
    return response.data
  },

  getCustomers: async (page = 1, limit = 10, search?: string) => {
    const response = await apiClient.get('/v1/admin/customers', {
      params: { page, limit, search },
    })
    return response.data
  },

  getCustomer: async (id: number) => {
    const response = await apiClient.get(`/v1/admin/customers/${id}`)
    return response.data
  },

  createCustomer: async (data: { name: string; email: string; phone: string }) => {
    const response = await apiClient.post('/v1/admin/customers', data)
    return response.data
  },

  updateCustomer: async (id: number, data: { name?: string; phone?: string }) => {
    const response = await apiClient.put(`/v1/admin/customers/${id}`, data)
    return response.data
  },

  deleteCustomer: async (id: number) => {
    const response = await apiClient.delete(`/v1/admin/customers/${id}`)
    return response.data
  },

  getSubscriptions: async (page = 1, limit = 10, status?: string) => {
    const response = await apiClient.get('/v1/admin/subscriptions', {
      params: { page, limit, status },
    })
    return response.data
  },

  approveSubscription: async (id: number) => {
    const response = await apiClient.post(`/v1/admin/subscriptions/${id}/approve`)
    return response.data
  },

  assignSubscription: async (customerId: number, packId: number) => {
    const response = await apiClient.post(
      `/v1/admin/customers/${customerId}/assign-subscription`,
      { packId }
    )
    return response.data
  },

  unassignSubscription: async (customerId: number, subscriptionId: number) => {
    const response = await apiClient.delete(
      `/v1/admin/customers/${customerId}/subscription/${subscriptionId}`
    )
    return response.data
  },
}
