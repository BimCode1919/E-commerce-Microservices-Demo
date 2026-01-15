// 📂 src/features/order/components/OrderHistory.jsx
import React, { useEffect, useState, useCallback } from 'react';
import { OrderApi } from '../../api/orderApi'; // Only keeps OrderApi
import { PaymentApi } from '../../api/paymentApi'; // Import the separated PaymentApi
import { jwtDecode } from 'jwt-decode';
import OrderDetailModal from './OrderDetailModal';
import './OrderHistory.css';

const OrderHistory = () => {
    const [orders, setOrders] = useState([]);
    const [selectedOrder, setSelectedOrder] = useState(null);
    const [loadingOrderNo, setLoadingOrderNo] = useState(null); // Tracks which order is loading payment link

    const token = localStorage.getItem("token");
    let userId = null;
    if (token) {
        try {
            const decoded = jwtDecode(token);
            // Assuming userId is stored in the 'sub' field of the JWT
            userId = decoded.sub; 
        } catch (err) {
            console.error("Invalid token");
        }
    }

    // --- FETCH DATA LOGIC ---
    const fetchOrders = useCallback(() => {
        if (userId) {
            OrderApi.getOrdersByUser(userId)
                // Assuming BE returns data as an array of orders, either in res.data or res.data.data
                .then((res) => setOrders(res.data.data || res.data)) 
                .catch((err) => console.error("Failed to fetch orders:", err));
        }
    }, [userId]);

    useEffect(() => {
        fetchOrders();
    }, [fetchOrders]);

    // --- REPAYMENT LOGIC (Using PaymentApi) ---
    const handleRepay = async (orderNo) => {
        setLoadingOrderNo(orderNo);
        try {
            // USE THE SEPARATED PAYMENT API
            const paymentData = await PaymentApi.getPaymentApprovalLink(orderNo);
            
            if (paymentData && paymentData.approvalUrl) {
                // Redirect the user to the PayPal payment page
                window.location.href = paymentData.approvalUrl;
            } else {
                alert('Could not create payment link. Please try again.');
            }
        } catch (err) {
            // Error thrown from PaymentApi.getPaymentApprovalLink
            console.error("Error creating payment link:", err);
            alert(`Payment Error: ${err.message || 'Unknown Error.'}`);
        } finally {
            setLoadingOrderNo(null);
        }
    };

    return (
        <div className="order-history">
            <h2 style={{ textAlign: 'center', color: '#034FBF', fontFamily: 'Arial, sans-serif' }}>Order History</h2>
            {orders.length === 0 ? (
                <p>No orders found.</p>
            ) : (
                <ul className="order-list">
                    {orders.map((order) => {
                        // Assume statuses requiring repayment are CREATED or PENDING
                        const isPending = order.status && (order.status.toUpperCase() === 'CREATED' || order.status.toUpperCase() === 'PENDING');
                        const isLoading = loadingOrderNo === order.orderNo;

                        return (
                            <li key={order.orderNo} className="order-item">
                                <div>
                                    <strong>Order No:</strong> {order.orderNo}<br />
                                    <strong>Status:</strong>{' '}
                                    <span className={`order-status ${order.status ? order.status.toLowerCase() : 'unknown'}`}>
                                        {order.status || 'UNKNOWN'}
                                    </span><br />
                                    <strong>Total:</strong> {order.totalAmount.toLocaleString('vi-VN')} {order.currency}<br />
                                    <strong>Date Placed:</strong> {new Date(order.createdAt).toLocaleString()}
                                </div>
                                <div className="order-actions">
                                    <button 
                                        onClick={() => setSelectedOrder(order)}
                                        disabled={isLoading}
                                    >
                                        View Detail
                                    </button>
                                    
                                    {/* REPAYMENT BUTTON */}
                                    {isPending && (
                                        <button 
                                            className="btn-repay"
                                            onClick={() => handleRepay(order.orderNo)}
                                            disabled={isLoading}
                                        >
                                            {isLoading ? 'Generating Link...' : 'Pay'}
                                        </button>
                                    )}
                                </div>
                            </li>
                        );
                    })}
                </ul>
            )}
            {selectedOrder && (
                <OrderDetailModal order={selectedOrder} onClose={() => setSelectedOrder(null)} />
            )}
        </div>
    );
};

export default OrderHistory;