import { useQuery, useMutation, useQueryClient } from 'react-query'
import { customerApi } from '../../api/customerApi'
import Layout from '../../components/Layout'
import { Package, Calendar, DollarSign, XCircle, History } from 'lucide-react'
import toast from 'react-hot-toast'
import { format } from 'date-fns'
import { useState } from 'react'
import { Link } from 'react-router-dom'

export default function CustomerSubscription() {
  const [showRequestModal, setShowRequestModal] = useState(false)
  const [selectedSku, setSelectedSku] = useState('')
  const queryClient = useQueryClient()

  const { data, isLoading, error } = useQuery(
    'current-subscription', 
    async () => {
      try {
        return await customerApi.getCurrentSubscription()
      } catch (err: any) {
        // If 404, it means no subscription - return null instead of throwing
        if (err.response?.status === 404) {
          return { success: true, subscription: null }
        }
        throw err
      }
    },
    {
      retry: false,
    }
  )

  const deactivateMutation = useMutation(customerApi.deactivateSubscription, {
    onSuccess: () => {
      queryClient.invalidateQueries(['current-subscription'])
      toast.success('Subscription deactivated successfully!')
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Failed to deactivate subscription')
    },
  })

  const requestMutation = useMutation(customerApi.requestSubscription, {
    onSuccess: () => {
      queryClient.invalidateQueries(['current-subscription'])
      setShowRequestModal(false)
      toast.success('Subscription request submitted successfully!')
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Failed to request subscription')
    },
  })

  // Mock subscription packs - in real app, fetch from API
  const availablePacks = [
    { sku: 'basic-plan', name: 'Basic Plan', price: 9.99 },
    { sku: 'standard-plan', name: 'Standard Plan', price: 19.99 },
    { sku: 'premium-plan', name: 'Premium Plan', price: 29.99 },
  ]

  if (isLoading) {
    return (
      <Layout role="CUSTOMER">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600"></div>
        </div>
      </Layout>
    )
  }

  const subscription = data?.subscription

  return (
    <Layout role="CUSTOMER">
      <div className="px-4 sm:px-6 lg:px-8">
        <div className="mb-6">
          <h1 className="text-3xl font-bold text-gray-900">My Subscription</h1>
          <p className="mt-2 text-sm text-gray-600">View and manage your subscription</p>
        </div>

        {!data?.subscription ? (
          <div className="bg-white shadow rounded-lg p-6">
            <div className="text-center">
              <Package className="mx-auto h-12 w-12 text-gray-400" />
              <h3 className="mt-2 text-sm font-medium text-gray-900">No Active Subscription</h3>
              <p className="mt-1 text-sm text-gray-500">You don't have an active subscription yet.</p>
              <div className="mt-6">
                <button
                  onClick={() => setShowRequestModal(true)}
                  className="inline-flex items-center px-4 py-2 border border-transparent shadow-sm text-sm font-medium rounded-md text-white bg-primary-600 hover:bg-primary-700"
                >
                  Request Subscription
                </button>
              </div>
            </div>
          </div>
        ) : (
          <div className="bg-white shadow rounded-lg overflow-hidden">
            <div className="p-6">
              <div className="flex items-center justify-between mb-4">
                <div className="flex items-center">
                  <Package className="h-8 w-8 text-primary-500 mr-3" />
                  <div>
                    <h2 className="text-2xl font-bold text-gray-900">{subscription.pack.name}</h2>
                    <p className="text-sm text-gray-500">SKU: {subscription.pack.sku}</p>
                  </div>
                </div>
                <span
                  className={`px-3 py-1 text-sm font-semibold rounded-full ${
                    subscription.isValid
                      ? 'bg-green-100 text-green-800'
                      : 'bg-red-100 text-red-800'
                  }`}
                >
                  {subscription.status}
                </span>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mt-6">
                <div className="flex items-center p-4 bg-gray-50 rounded-lg">
                  <DollarSign className="h-6 w-6 text-primary-500 mr-3" />
                  <div>
                    <p className="text-sm text-gray-500">Price</p>
                    <p className="text-lg font-semibold text-gray-900">${subscription.pack.price}</p>
                  </div>
                </div>
                <div className="flex items-center p-4 bg-gray-50 rounded-lg">
                  <Calendar className="h-6 w-6 text-primary-500 mr-3" />
                  <div>
                    <p className="text-sm text-gray-500">Validity</p>
                    <p className="text-lg font-semibold text-gray-900">{subscription.pack.validityMonths} months</p>
                  </div>
                </div>
                {subscription.expiresAt && (
                  <div className="flex items-center p-4 bg-gray-50 rounded-lg">
                    <Calendar className="h-6 w-6 text-primary-500 mr-3" />
                    <div>
                      <p className="text-sm text-gray-500">Expires</p>
                      <p className="text-lg font-semibold text-gray-900">
                        {format(new Date(subscription.expiresAt), 'MMM d, yyyy')}
                      </p>
                    </div>
                  </div>
                )}
              </div>

              {subscription.isValid && (
                <div className="mt-6 flex space-x-3">
                  <button
                    onClick={() => {
                      if (confirm('Are you sure you want to deactivate your subscription?')) {
                        deactivateMutation.mutate()
                      }
                    }}
                    className="inline-flex items-center px-4 py-2 border border-transparent text-sm font-medium rounded-md text-white bg-red-600 hover:bg-red-700"
                  >
                    <XCircle className="w-4 h-4 mr-2" />
                    Deactivate Subscription
                  </button>
                  <Link
                    to="/customer/dashboard"
                    className="inline-flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-md text-gray-700 bg-white hover:bg-gray-50"
                  >
                    <History className="w-4 h-4 mr-2" />
                    View History
                  </Link>
                </div>
              )}
            </div>
          </div>
        )}

        {showRequestModal && (
          <div className="fixed z-10 inset-0 overflow-y-auto">
            <div className="flex items-end justify-center min-h-screen pt-4 px-4 pb-20 text-center sm:block sm:p-0">
              <div className="fixed inset-0 bg-gray-500 bg-opacity-75 transition-opacity" onClick={() => setShowRequestModal(false)}></div>
              <div className="inline-block align-bottom bg-white rounded-lg text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:align-middle sm:max-w-lg sm:w-full">
                <div className="bg-white px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
                  <h3 className="text-lg leading-6 font-medium text-gray-900 mb-4">Request Subscription</h3>
                  <div className="space-y-3">
                    {availablePacks.map((pack) => (
                      <button
                        key={pack.sku}
                        onClick={() => {
                          setSelectedSku(pack.sku)
                          requestMutation.mutate(pack.sku)
                        }}
                        className="w-full text-left p-4 border-2 border-gray-200 rounded-lg hover:border-primary-500 hover:bg-primary-50 transition"
                      >
                        <div className="flex justify-between items-center">
                          <div>
                            <p className="font-medium text-gray-900">{pack.name}</p>
                            <p className="text-sm text-gray-500">SKU: {pack.sku}</p>
                          </div>
                          <p className="text-lg font-semibold text-primary-600">${pack.price}</p>
                        </div>
                      </button>
                    ))}
                  </div>
                </div>
                <div className="bg-gray-50 px-4 py-3 sm:px-6 sm:flex sm:flex-row-reverse">
                  <button
                    type="button"
                    onClick={() => setShowRequestModal(false)}
                    className="w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 sm:ml-3 sm:w-auto sm:text-sm"
                  >
                    Cancel
                  </button>
                </div>
              </div>
            </div>
          </div>
        )}
      </div>
    </Layout>
  )
}
