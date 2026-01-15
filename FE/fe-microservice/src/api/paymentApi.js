// 📂 src/api/paymentApi.js
import api from '../config/CustomAxios'; // Đảm bảo đường dẫn tới CustomAxios là chính xác

const PAYMENT_BASE_URL = '/payment-service/paypal'; 

export const PaymentApi = {
    /**
     * Lấy link thanh toán (Approval URL) từ BE PayPal Service.
     * Endpoint: GET /payment-service/paypal/pay?orderNo=...
     * @param {string} orderNo Mã đơn hàng cần thanh toán.
     * @returns {Promise<object>} Response data chứa approvalUrl
     */
    getPaymentApprovalLink: async (orderNo) => {
        try {
            const response = await api.get(PAYMENT_BASE_URL + '/pay', {
                params: { orderNo }
            });
            
            // Trả về data bên trong BaseResponse<T>
            // Giả định response.data là { status: 200, data: { ... } }
            if (response.data && response.data.data) {
                return response.data.data;
            }
            throw new Error(response.data.message || "Invalid API response structure.");
        } catch (error) {
            console.error("Payment API Error:", error.response || error);
            throw new Error(error.response?.data?.message || error.message || "Failed to retrieve payment link.");
        }
    },

    // Có thể thêm các hàm success, cancel nếu cần gọi trực tiếp từ FE
    // checkPaymentStatus: (orderNo) => api.get(PAYMENT_BASE_URL + `/status?orderNo=${orderNo}`),
};