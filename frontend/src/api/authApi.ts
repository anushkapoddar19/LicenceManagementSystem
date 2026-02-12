import apiClient from './client'

export interface LoginRequest {
  email: string
  password: string
}

export interface LoginResponse {
  success: boolean
  token: string
  email: string
  name?: string
  phone?: string
  expiresIn: number
}

export interface SignupRequest {
  name: string
  email: string
  password: string
  phone: string
}

export const authApi = {
  adminLogin: async (data: LoginRequest): Promise<LoginResponse> => {
    const response = await apiClient.post<LoginResponse>('/admin/login', data)
    return response.data
  },

  customerLogin: async (data: LoginRequest): Promise<LoginResponse> => {
    const response = await apiClient.post<LoginResponse>('/customer/login', data)
    return response.data
  },

  customerSignup: async (data: SignupRequest): Promise<LoginResponse> => {
    const response = await apiClient.post<LoginResponse>('/customer/signup', data)
    return response.data
  },
}
