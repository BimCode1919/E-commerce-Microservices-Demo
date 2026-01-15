import { createBrowserRouter } from 'react-router-dom';
// Components cần thêm
import ProtectedRoute from './components/ProtectedRoute';

import HomePage from './pages/client/HomePage';
import ProductPage from './pages/client/ProductPage';
import NotFoundPage from './pages/NotFoundPage';

// Admin Pages
import AdminDashboard from './pages/admin/AdminDashboard';
import AdminUser from './pages/admin/AdminUser';

// Seller Pages
import SellerDashboard from './pages/seller/SellerDashboard'
import SellerProducts from './pages/seller/SellerProducts'

//Member Pages
import MemberDashboard from './pages/member/HomePage'
import MemberProduct from './pages/member/ProductPage'
import OrderHistory from './features/order/History';
import UserProfile from './pages/member/ProfilePage'

// Layouts
import AdminLayout from './components/layout/admin/AdminLayout';
import ClientLayout from './components/layout/client/ClientLayout';
import SellerLayout from './components/layout/seller/SellerLayout'
import MemberLayout from './components/layout/member/MemberLayout';




const router = createBrowserRouter([
  {
    path: '/',
    element: <ClientLayout />,
    children: [
      {
        index: true,
        element: <HomePage />,
      },
      {
        path: 'products',
        element: <ProductPage />,
      },
    ],
  },

  {
    path: '/admin',
    element: <ProtectedRoute allowedRoles={['admin']} />,
    children: [
      {
        element: <AdminLayout />,
        children: [
          {
            index: true,
            element: <AdminDashboard />,
          },
          {
            path: 'users',
            element: <AdminUser />,
          },
        ],
      },
    ],
  },

  {
    path: '/seller',
    element: <ProtectedRoute allowedRoles={['seller']} />,
    children: [
      {
        element: <SellerLayout />,
        children: [
          {
            index: true,
            element: <SellerDashboard />,
          },
          {
            path: 'products',
            element: <SellerProducts />,
          }
        ],
      },
    ],
  },

  {
    path: '/user',
    element: <ProtectedRoute allowedRoles={['user']} />,
    children: [
      {
        element: <MemberLayout />,
        children: [
          {
            index: true,
            element: <MemberDashboard />,
          },
          {
            path: 'products',
            element: <MemberProduct />,
          },
          {
            path: 'orders',
            element: <OrderHistory />
          },
          {
            path: 'profile',
            element: <UserProfile />
          }
        ],
      },
    ],
  },

  {
    path: '*',
    element: <NotFoundPage />,
  },
]);

export default router;