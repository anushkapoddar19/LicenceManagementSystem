import apiClient from './client'

export interface CustomerSubscription {
  id: number
  pack: {
    name: string
    sku: string
    price: number
    validityMonths: number
  }
  status: string
  assignedAt: string | null
  expiresAt: string | null
  isValid: boolean
}

export interface SubscriptionHistoryItem {
  id: number
  packName: string
  status: string
  assignedAt: string | null
  expiresAt: string | null
}

export const customerApi = {
  getCurrentSubscription: async (): Promise<{
    success: boolean
    subscription: CustomerSubscription
  }> => {
    const response = await apiClient.get('/v1/customer/subscription')
    return response.data
  },

  requestSubscription: async (sku: string) => {
    const response = await apiClient.post('/v1/customer/subscription', { sku })
    return response.data
  },

  deactivateSubscription: async () => {
    const response = await apiClient.delete('/v1/customer/subscription')
    return response.data
  },

  getSubscriptionHistory: async (page = 1, limit = 10, sort = 'desc') => {
    const response = await apiClient.get('/v1/customer/subscription-history', {
      params: { page, limit, sort },
    })
    return response.data
  },
}
