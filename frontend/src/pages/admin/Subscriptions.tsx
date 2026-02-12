import { useState } from 'react'
import { useQuery, useMutation, useQueryClient } from 'react-query'
import { adminApi } from '../../api/adminApi'
import Layout from '../../components/Layout'
import { CheckCircle, XCircle, Package } from 'lucide-react'
import toast from 'react-hot-toast'

export default function Subscriptions() {
  const [page, setPage] = useState(1)
  const [status, setStatus] = useState<string>('')
  const queryClient = useQueryClient()

  const { data, isLoading } = useQuery(
    ['subscriptions', page, status],
    () => adminApi.getSubscriptions(page, 10, status || undefined)
  )

  const approveMutation = useMutation(adminApi.approveSubscription, {
    onSuccess: () => {
      queryClient.invalidateQueries(['subscriptions'])
      toast.success('Subscription approved successfully!')
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Failed to approve subscription')
    },
  })

  if (isLoading) {
    return (
      <Layout role="ADMIN">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600"></div>
        </div>
      </Layout>
    )
  }

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'active':
        return 'bg-green-100 text-green-800'
      case 'requested':
        return 'bg-yellow-100 text-yellow-800'
      case 'approved':
        return 'bg-blue-100 text-blue-800'
      case 'inactive':
        return 'bg-gray-100 text-gray-800'
      case 'expired':
        return 'bg-red-100 text-red-800'
      default:
        return 'bg-gray-100 text-gray-800'
    }
  }

  return (
    <Layout role="ADMIN">
      <div className="px-4 sm:px-6 lg:px-8">
        <div className="mb-6">
          <h1 className="text-3xl font-bold text-gray-900">Subscriptions</h1>
          <p className="mt-2 text-sm text-gray-600">Manage all customer subscriptions</p>
        </div>

        <div className="mb-4">
          <select
            value={status}
            onChange={(e) => {
              setStatus(e.target.value)
              setPage(1)
            }}
            className="block w-full sm:w-auto border border-gray-300 rounded-md shadow-sm py-2 px-3 focus:outline-none focus:ring-primary-500 focus:border-primary-500"
          >
            <option value="">All Statuses</option>
            <option value="requested">Requested</option>
            <option value="approved">Approved</option>
            <option value="active">Active</option>
            <option value="inactive">Inactive</option>
            <option value="expired">Expired</option>
          </select>
        </div>

        <div className="bg-white shadow overflow-hidden sm:rounded-md">
          <ul className="divide-y divide-gray-200">
            {data?.subscriptions?.map((subscription: any) => (
              <li key={subscription.id}>
                <div className="px-4 py-4 sm:px-6">
                  <div className="flex items-center justify-between">
                    <div className="flex items-center">
                      <Package className="h-5 w-5 text-primary-500 mr-3" />
                      <div>
                        <p className="text-sm font-medium text-gray-900">{subscription.packName}</p>
                        <p className="text-sm text-gray-500">Customer ID: {subscription.customerId}</p>
                        <p className="text-xs text-gray-400 mt-1">
                          ${subscription.price} | {subscription.validityMonths} month(s) | SKU: {subscription.packSku}
                        </p>
                      </div>
                    </div>
                    <div className="flex items-center space-x-4">
                      <span className={`px-2 py-1 text-xs font-semibold rounded-full ${getStatusColor(subscription.status)}`}>
                        {subscription.status}
                      </span>
                      {subscription.status === 'requested' && (
                        <button
                          onClick={() => approveMutation.mutate(subscription.id)}
                          className="inline-flex items-center px-3 py-1 border border-transparent text-sm leading-4 font-medium rounded-md text-white bg-green-600 hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500"
                        >
                          <CheckCircle className="w-4 h-4 mr-1" />
                          Approve
                        </button>
                      )}
                    </div>
                  </div>
                </div>
              </li>
            ))}
          </ul>
        </div>
      </div>
    </Layout>
  )
}
