// 📂 src/features/cart/api/cartApi.js
import api from '../config/CustomAxios';

const BASE_URL='/order-service'

export const CartApi = {
  getCart: (userId) => api.get(BASE_URL + `/api/orders/cart/${userId}`),

  addToCart: (userId, items) => api.post(BASE_URL + `/api/orders/cart/${userId}/add`, items),

  clearCart: (userId) => api.delete(BASE_URL + `/api/orders/cart/${userId}/clear`),

  updateQuantity: (userId, productId, quantity) =>
    api.put(BASE_URL + `/api/orders/cart/${userId}/items/${productId}?quantity=${quantity}`),

  removeItem: (userId, productId) =>
    api.delete(BASE_URL + `/api/orders/cart/${userId}/items/${productId}`)
};
