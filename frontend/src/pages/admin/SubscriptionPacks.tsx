import { useState } from 'react'
import { useQuery, useMutation, useQueryClient } from 'react-query'
import { adminApi } from '../../api/adminApi'
import Layout from '../../components/Layout'
import { Plus, Edit, Trash2, Package } from 'lucide-react'
import toast from 'react-hot-toast'

export default function SubscriptionPacks() {
  const [page, setPage] = useState(1)
  const [showModal, setShowModal] = useState(false)
  const [editingPack, setEditingPack] = useState<any>(null)
  const queryClient = useQueryClient()

  const { data, isLoading, refetch } = useQuery(
    ['subscription-packs', page],
    () => adminApi.getSubscriptionPacks(page, 10),
    {
      refetchOnWindowFocus: false,
    }
  )

  const createMutation = useMutation(adminApi.createSubscriptionPack, {
    onSuccess: async (response) => {
      setShowModal(false)
      toast.success('Subscription pack created successfully!')
      
      // Reset to page 1 to see the new pack (new packs usually appear first)
      if (page !== 1) {
        setPage(1)
      }
      
      // Optimistically update cache
      const newPack = response.pack
      queryClient.setQueriesData({ queryKey: ['subscription-packs'] }, (oldData: any) => {
        if (!oldData) return oldData
        return {
          ...oldData,
          packs: [newPack, ...(oldData.packs || [])],
          pagination: {
            ...oldData.pagination,
            total: (oldData.pagination?.total || 0) + 1
          }
        }
      })
      
      // Force refetch to ensure data is fresh
      await refetch()
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Failed to create pack')
    },
  })

  const updateMutation = useMutation(
    ({ id, data }: { id: number; data: any }) => adminApi.updateSubscriptionPack(id, data),
    {
      onSuccess: async () => {
        setShowModal(false)
        setEditingPack(null)
        toast.success('Subscription pack updated successfully!')
        await queryClient.invalidateQueries({ queryKey: ['subscription-packs'] })
        await queryClient.refetchQueries({ queryKey: ['subscription-packs'] })
      },
      onError: (error: any) => {
        toast.error(error.response?.data?.message || 'Failed to update pack')
      },
    }
  )

  const deleteMutation = useMutation(adminApi.deleteSubscriptionPack, {
    onSuccess: async () => {
      toast.success('Subscription pack deleted successfully!')
      await queryClient.invalidateQueries({ queryKey: ['subscription-packs'] })
      await queryClient.refetchQueries({ queryKey: ['subscription-packs'] })
    },
    onError: (error: any) => {
      toast.error(error.response?.data?.message || 'Failed to delete pack')
    },
  })

  const handleSubmit = (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault()
    const formData = new FormData(e.currentTarget)
    const data = {
      name: formData.get('name') as string,
      description: formData.get('description') as string,
      sku: formData.get('sku') as string,
      price: parseFloat(formData.get('price') as string),
      validityMonths: parseInt(formData.get('validityMonths') as string),
    }

    if (editingPack) {
      updateMutation.mutate({ id: editingPack.id, data })
    } else {
      createMutation.mutate(data)
    }
  }

  if (isLoading) {
    return (
      <Layout role="ADMIN">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600"></div>
        </div>
      </Layout>
    )
  }

  return (
    <Layout role="ADMIN">
      <div className="px-4 sm:px-6 lg:px-8">
        <div className="sm:flex sm:items-center mb-6">
          <div className="sm:flex-auto">
            <h1 className="text-3xl font-bold text-gray-900">Subscription Packs</h1>
            <p className="mt-2 text-sm text-gray-600">Manage subscription plans and packages</p>
          </div>
          <div className="mt-4 sm:mt-0 sm:ml-16 sm:flex-none">
            <button
              onClick={() => {
                setEditingPack(null)
                setShowModal(true)
              }}
              className="inline-flex items-center justify-center rounded-md border border-transparent bg-primary-600 px-4 py-2 text-sm font-medium text-white shadow-sm hover:bg-primary-700 focus:outline-none focus:ring-2 focus:ring-primary-500 focus:ring-offset-2"
            >
              <Plus className="w-4 h-4 mr-2" />
              Add Pack
            </button>
          </div>
        </div>

        <div className="bg-white shadow overflow-hidden sm:rounded-md">
          <ul className="divide-y divide-gray-200">
            {data?.packs?.map((pack: any) => (
              <li key={pack.id}>
                <div className="px-4 py-4 sm:px-6">
                  <div className="flex items-center justify-between">
                    <div className="flex items-center">
                      <Package className="h-5 w-5 text-primary-500 mr-3" />
                      <div>
                        <p className="text-sm font-medium text-gray-900">{pack.name}</p>
                        <p className="text-sm text-gray-500">{pack.description}</p>
                        <p className="text-xs text-gray-400 mt-1">
                          SKU: {pack.sku} | ${pack.price} | {pack.validityMonths} month(s)
                        </p>
                      </div>
                    </div>
                    <div className="flex space-x-2">
                      <button
                        onClick={() => {
                          setEditingPack(pack)
                          setShowModal(true)
                        }}
                        className="text-primary-600 hover:text-primary-900"
                      >
                        <Edit className="w-5 h-5" />
                      </button>
                      <button
                        onClick={() => {
                          if (confirm('Are you sure you want to delete this pack?')) {
                            deleteMutation.mutate(pack.id)
                          }
                        }}
                        className="text-red-600 hover:text-red-900"
                      >
                        <Trash2 className="w-5 h-5" />
                      </button>
                    </div>
                  </div>
                </div>
              </li>
            ))}
          </ul>
        </div>

        {showModal && (
          <div className="fixed z-10 inset-0 overflow-y-auto">
            <div className="flex items-end justify-center min-h-screen pt-4 px-4 pb-20 text-center sm:block sm:p-0">
              <div className="fixed inset-0 bg-gray-500 bg-opacity-75 transition-opacity" onClick={() => setShowModal(false)}></div>
              <div className="inline-block align-bottom bg-white rounded-lg text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:align-middle sm:max-w-lg sm:w-full">
                <form onSubmit={handleSubmit}>
                  <div className="bg-white px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
                    <h3 className="text-lg leading-6 font-medium text-gray-900 mb-4">
                      {editingPack ? 'Edit Subscription Pack' : 'Create Subscription Pack'}
                    </h3>
                    <div className="space-y-4">
                      <div>
                        <label className="block text-sm font-medium text-gray-700">Name</label>
                        <input
                          type="text"
                          name="name"
                          required
                          defaultValue={editingPack?.name}
                          className="mt-1 block w-full border border-gray-300 rounded-md shadow-sm py-2 px-3 focus:outline-none focus:ring-primary-500 focus:border-primary-500"
                        />
                      </div>
                      <div>
                        <label className="block text-sm font-medium text-gray-700">Description</label>
                        <textarea
                          name="description"
                          required
                          defaultValue={editingPack?.description}
                          rows={3}
                          className="mt-1 block w-full border border-gray-300 rounded-md shadow-sm py-2 px-3 focus:outline-none focus:ring-primary-500 focus:border-primary-500"
                        />
                      </div>
                      <div>
                        <label className="block text-sm font-medium text-gray-700">SKU</label>
                        <input
                          type="text"
                          name="sku"
                          required
                          defaultValue={editingPack?.sku}
                          className="mt-1 block w-full border border-gray-300 rounded-md shadow-sm py-2 px-3 focus:outline-none focus:ring-primary-500 focus:border-primary-500"
                        />
                      </div>
                      <div className="grid grid-cols-2 gap-4">
                        <div>
                          <label className="block text-sm font-medium text-gray-700">Price</label>
                          <input
                            type="number"
                            step="0.01"
                            name="price"
                            required
                            defaultValue={editingPack?.price}
                            className="mt-1 block w-full border border-gray-300 rounded-md shadow-sm py-2 px-3 focus:outline-none focus:ring-primary-500 focus:border-primary-500"
                          />
                        </div>
                        <div>
                          <label className="block text-sm font-medium text-gray-700">Validity (Months)</label>
                          <input
                            type="number"
                            min="1"
                            max="12"
                            name="validityMonths"
                            required
                            defaultValue={editingPack?.validityMonths}
                            className="mt-1 block w-full border border-gray-300 rounded-md shadow-sm py-2 px-3 focus:outline-none focus:ring-primary-500 focus:border-primary-500"
                          />
                        </div>
                      </div>
                    </div>
                  </div>
                  <div className="bg-gray-50 px-4 py-3 sm:px-6 sm:flex sm:flex-row-reverse">
                    <button
                      type="submit"
                      className="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-primary-600 text-base font-medium text-white hover:bg-primary-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary-500 sm:ml-3 sm:w-auto sm:text-sm"
                    >
                      {editingPack ? 'Update' : 'Create'}
                    </button>
                    <button
                      type="button"
                      onClick={() => {
                        setShowModal(false)
                        setEditingPack(null)
                      }}
                      className="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-sm"
                    >
                      Cancel
                    </button>
                  </div>
                </form>
              </div>
            </div>
          </div>
        )}
      </div>
    </Layout>
  )
}
