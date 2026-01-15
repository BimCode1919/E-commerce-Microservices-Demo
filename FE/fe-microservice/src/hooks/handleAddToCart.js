// 📂 src/hooks/handleAddToCart.js
import { isAuthenticated } from '../utils/auth';
import { useAuth } from '../context/AuthContext';
import { useCart } from '../context/CartContext';
import { jwtDecode } from 'jwt-decode';
import { CartApi } from '../api/cartApi';

export const useCartHandler = () => {
  const { handleOpenModal } = useAuth();
  const { cartItems, setCartItems } = useCart(); // 👈 cần thêm setCartItems vào context

  const handleAddToCart = async (product) => {
    if (!isAuthenticated()) {
      handleOpenModal();
      return;
    }

    const token = localStorage.getItem("token");
    const decoded = jwtDecode(token);
    const role = decoded?.roles?.role?.[0]?.toLowerCase();
    const userId = decoded?.sub;

    if (role === 'role_user') {
      const item = {
        productId: product.id,
        productName: product.name,
        unitPrice: product.price,
        quantity: 1
      };

      try {
        const res = await CartApi.addToCart(userId, [item]);
        setCartItems(res.data); // cập nhật lại giỏ hàng từ Redis
      } catch (err) {
        console.error("Failed to add to cart:", err);
      }
    } else {
      console.warn("Only ROLE_USER can add to cart.");
    }
  };

  return { handleAddToCart };
};
