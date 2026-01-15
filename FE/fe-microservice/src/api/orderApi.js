// 📂 src/features/order/api/orderApi.js
import api from '../config/CustomAxios';

const BASE_URL='/order-service'

export const OrderApi = {
  checkout: (userId) => api.post(BASE_URL + `/api/orders/${userId}/checkout`),

  getOrdersByUser: (userId) => api.get(BASE_URL + `/api/orders/${userId}`)
};
