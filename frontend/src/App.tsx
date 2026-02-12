import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { Toaster } from 'react-hot-toast'
import { useAuthStore } from './store/authStore'
import LoginPage from './pages/LoginPage'
import AdminDashboard from './pages/admin/AdminDashboard'
import CustomerDashboard from './pages/customer/CustomerDashboard'
import SubscriptionPacks from './pages/admin/SubscriptionPacks'
import Customers from './pages/admin/Customers'
import Subscriptions from './pages/admin/Subscriptions'
import CustomerSubscription from './pages/customer/CustomerSubscription'
import ProtectedRoute from './components/ProtectedRoute'

function App() {
  const { user, isAuthenticated } = useAuthStore()

  return (
    <BrowserRouter>
      <Toaster position="top-right" />
      <Routes>
        <Route 
          path="/login" 
          element={isAuthenticated ? <Navigate to={user?.role === 'ADMIN' ? '/admin/dashboard' : '/customer/subscription'} /> : <LoginPage />} 
        />
        <Route 
          path="/admin/dashboard" 
          element={<ProtectedRoute role="ADMIN"><AdminDashboard /></ProtectedRoute>} 
        />
        <Route 
          path="/admin/subscription-packs" 
          element={<ProtectedRoute role="ADMIN"><SubscriptionPacks /></ProtectedRoute>} 
        />
        <Route 
          path="/admin/customers" 
          element={<ProtectedRoute role="ADMIN"><Customers /></ProtectedRoute>} 
        />
        <Route 
          path="/admin/subscriptions" 
          element={<ProtectedRoute role="ADMIN"><Subscriptions /></ProtectedRoute>} 
        />
        <Route 
          path="/customer/subscription" 
          element={<ProtectedRoute role="CUSTOMER"><CustomerSubscription /></ProtectedRoute>} 
        />
        <Route 
          path="/customer/dashboard" 
          element={<ProtectedRoute role="CUSTOMER"><CustomerDashboard /></ProtectedRoute>} 
        />
        <Route path="/" element={<Navigate to="/login" />} />
      </Routes>
    </BrowserRouter>
  )
}

export default App
