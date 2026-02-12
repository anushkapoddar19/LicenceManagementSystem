import { useQuery } from 'react-query'
import { customerApi } from '../../api/customerApi'
import Layout from '../../components/Layout'
import { History, Calendar, Package } from 'lucide-react'
import { format } from 'date-fns'

export default function CustomerDashboard() {
  const { data, isLoading } = useQuery('subscription-history', () =>
    customerApi.getSubscriptionHistory(1, 10, 'desc')
  )

  if (isLoading) {
    return (
      <Layout role="CUSTOMER">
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
    <Layout role="CUSTOMER">
      <div className="px-4 sm:px-6 lg:px-8">
        <div className="mb-6">
          <h1 className="text-3xl font-bold text-gray-900">Subscription History</h1>
          <p className="mt-2 text-sm text-gray-600">View your subscription history</p>
        </div>

        <div className="bg-white shadow rounded-lg overflow-hidden">
          {data?.history && data.history.length > 0 ? (
            <ul className="divide-y divide-gray-200">
              {data.history.map((item: any) => (
                <li key={item.id} className="px-6 py-4">
                  <div className="flex items-center justify-between">
                    <div className="flex items-center">
                      <Package className="h-5 w-5 text-primary-500 mr-3" />
                      <div>
                        <p className="text-sm font-medium text-gray-900">{item.packName}</p>
                        {item.assignedAt && (
                          <p className="text-sm text-gray-500">
                            Assigned: {format(new Date(item.assignedAt), 'MMM d, yyyy')}
                          </p>
                        )}
                        {item.expiresAt && (
                          <p className="text-sm text-gray-500">
                            Expires: {format(new Date(item.expiresAt), 'MMM d, yyyy')}
                          </p>
                        )}
                      </div>
                    </div>
                    <span className={`px-3 py-1 text-xs font-semibold rounded-full ${getStatusColor(item.status)}`}>
                      {item.status}
                    </span>
                  </div>
                </li>
              ))}
            </ul>
          ) : (
            <div className="text-center py-12">
              <History className="mx-auto h-12 w-12 text-gray-400" />
              <h3 className="mt-2 text-sm font-medium text-gray-900">No history</h3>
              <p className="mt-1 text-sm text-gray-500">You don't have any subscription history yet.</p>
            </div>
          )}
        </div>
      </div>
    </Layout>
  )
}
