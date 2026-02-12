import { useQuery } from 'react-query'
import { adminApi } from '../../api/adminApi'
import Layout from '../../components/Layout'
import { Users, Package, Clock, DollarSign, Activity } from 'lucide-react'
import { format } from 'date-fns'

function AdminDashboard() {
  const { data, isLoading } = useQuery('dashboard', adminApi.getDashboard)

  if (isLoading) {
    return (
      <Layout role="ADMIN">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600"></div>
        </div>
      </Layout>
    )
  }

  const dashboard = data?.data

  const stats = [
    {
      name: 'Total Customers',
      value: dashboard?.totalCustomers || 0,
      icon: Users,
      color: 'bg-blue-500',
    },
    {
      name: 'Active Subscriptions',
      value: dashboard?.activeSubscriptions || 0,
      icon: Package,
      color: 'bg-green-500',
    },
    {
      name: 'Pending Requests',
      value: dashboard?.pendingRequests || 0,
      icon: Clock,
      color: 'bg-yellow-500',
    },
    {
      name: 'Total Revenue',
      value: `$${dashboard?.totalRevenue?.toFixed(2) || '0.00'}`,
      icon: DollarSign,
      color: 'bg-purple-500',
    },
  ]

  return (
    <Layout role="ADMIN">
      <div className="px-4 sm:px-6 lg:px-8">
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900">Admin Dashboard</h1>
          <p className="mt-2 text-sm text-gray-600">Overview of your license management system</p>
        </div>

        <div className="grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-4 mb-8">
          {stats.map((stat) => {
            const Icon = stat.icon
            return (
              <div key={stat.name} className="bg-white overflow-hidden shadow rounded-lg">
                <div className="p-5">
                  <div className="flex items-center">
                    <div className={`flex-shrink-0 ${stat.color} rounded-md p-3`}>
                      <Icon className="h-6 w-6 text-white" />
                    </div>
                    <div className="ml-5 w-0 flex-1">
                      <dl>
                        <dt className="text-sm font-medium text-gray-500 truncate">{stat.name}</dt>
                        <dd className="text-lg font-semibold text-gray-900">{stat.value}</dd>
                      </dl>
                    </div>
                  </div>
                </div>
              </div>
            )
          })}
        </div>

        <div className="bg-white shadow rounded-lg">
          <div className="px-4 py-5 sm:p-6">
            <h3 className="text-lg leading-6 font-medium text-gray-900 mb-4">Recent Activities</h3>
            {dashboard?.recentActivities && dashboard.recentActivities.length > 0 ? (
              <div className="flow-root">
                <ul className="-mb-8">
                  {dashboard.recentActivities.map((activity, idx) => (
                    <li key={idx}>
                      <div className="relative pb-8">
                        {idx !== dashboard.recentActivities.length - 1 && (
                          <span
                            className="absolute top-4 left-4 -ml-px h-full w-0.5 bg-gray-200"
                            aria-hidden="true"
                          />
                        )}
                        <div className="relative flex space-x-3">
                          <div>
                            <span className="h-8 w-8 rounded-full bg-primary-500 flex items-center justify-center ring-8 ring-white">
                              <Activity className="h-4 w-4 text-white" />
                            </span>
                          </div>
                          <div className="min-w-0 flex-1 pt-1.5 flex justify-between space-x-4">
                            <div>
                              <p className="text-sm text-gray-500">
                                <span className="font-medium text-gray-900">{activity.customer}</span>{' '}
                                {activity.type === 'subscription_approved' ? 'subscription approved' : 'subscription assigned'} -{' '}
                                <span className="font-medium">{activity.pack}</span>
                              </p>
                            </div>
                            <div className="text-right text-sm whitespace-nowrap text-gray-500">
                              {format(new Date(activity.timestamp), 'MMM d, yyyy')}
                            </div>
                          </div>
                        </div>
                      </div>
                    </li>
                  ))}
                </ul>
              </div>
            ) : (
              <p className="text-sm text-gray-500">No recent activities</p>
            )}
          </div>
        </div>
      </div>
    </Layout>
  )
}

export default AdminDashboard
