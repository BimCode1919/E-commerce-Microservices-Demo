import React from 'react';
import Modal from '../../components/common/Modal';
import './OrderDetailModal.css';

const OrderDetailModal = ({ order, onClose }) => {
  const total = order.totalAmount.toLocaleString('vi-VN');

  return (
    <Modal show={true} onClose={onClose}>
      <div className="order-detail-modal">
        <div className="order-header">
          <h3>Order No: {order.orderNo}</h3>
        </div>

        <div className="order-items">
          <div className="order-items__header">
            {/* <span>Image</span> */}
            <span>Name</span>
            <span>Quantity</span>
            <span>Unit Price</span>
            <span>Total Price</span>
          </div>

          {order.items.map((item) => (
            <div key={item.productId} className="order-items__row">
              {/* <img
                src={item.imageUrl || '/default-product.jpg'}
                alt={item.productName}
                className="order-items__image"
              /> */}
              <span>{item.productName}</span>
              <span>{item.quantity}</span>
              <span>{item.unitPrice.toLocaleString('vi-VN')} VND</span>
              <span>{item.totalPrice.toLocaleString('vi-VN')} VND</span>
            </div>
          ))}
        </div>

        <div className="order-total">
          <p><strong>Total:</strong> {total} VND</p>
        </div>
      </div>
    </Modal>
  );
};

export default OrderDetailModal;
