import React, { useEffect, useState } from 'react';
import Modal from '../../components/common/Modal';
import { useCart } from '../../context/CartContext';
import { CartApi } from '../../api/cartApi';
import { jwtDecode } from 'jwt-decode';
import './CartModal.css';
import { OrderApi } from '../../api/orderApi';

const CartModal = () => {
  const { showCartModal, closeCartModal, setCartItems } = useCart();
  const [items, setItems] = useState([]);

  const token = localStorage.getItem("token");
  let userId = null;
  if (token) {
    try {
      const decoded = jwtDecode(token);
      userId = decoded.sub;
    } catch (err) {
      console.error("Invalid token");
    }
  }

  const fetchCart = async () => {
    try {
      const res = await CartApi.getCart(userId);
      setItems(res.data);
      setCartItems(res.data);
    } catch (err) {
      console.error("Failed to fetch cart:", err);
    }
  };

  useEffect(() => {
    if (showCartModal && userId) {
      fetchCart();
    }
  }, [showCartModal]);

  const handleRemoveItem = async (productId) => {
    try {
      const res = await CartApi.removeItem(userId, productId);
      setItems(res.data);
      setCartItems(res.data);
    } catch (err) {
      console.error("Failed to remove item:", err);
    }
  };

  const handleUpdateQuantity = async (productId, quantity) => {
    try {
      const res = await CartApi.updateQuantity(userId, productId, quantity);
      setItems(res.data);
      setCartItems(res.data);
    } catch (err) {
      console.error("Failed to update quantity:", err);
    }
  };

  const handleClearCart = async () => {
    try {
      await CartApi.clearCart(userId);
      setItems([]);
      setCartItems([]);
    } catch (err) {
      console.error("Failed to clear cart:", err);
    }
  };

  const handleCheckout = async () => {
    try {
      const res = await OrderApi.checkout(userId);
      alert(`Checkout successful! Order No: ${res.data.orderNo}`);
      setItems([]);
      setCartItems([]);
      closeCartModal();
    } catch (err) {
      console.error("Checkout failed:", err);
      alert("Checkout failed. Please try again.");
    }
  };

  return (
    <Modal show={showCartModal} onClose={closeCartModal}>
      <div className="cart-modal">
        <h2>Your Cart</h2>
        {items.length === 0 ? (
          <p>Your cart is empty.</p>
        ) : (
          <>
            <ul className="cart-modal__list">
              {items.map((item) => (
                <li key={item.productId} className="cart-modal__item">
                  <strong>{item.productName}</strong> × {item.quantity}
                  <div className="cart-modal__actions">
                    <button onClick={() => handleUpdateQuantity(item.productId, item.quantity + 1)}>+</button>
                    <button onClick={() => handleUpdateQuantity(item.productId, item.quantity - 1)} disabled={item.quantity <= 1}>−</button>
                    <button onClick={() => handleRemoveItem(item.productId)}>Remove</button>
                  </div>
                </li>
              ))}
            </ul>
            <div className="cart-modal__footer">
              <button className="cart-modal__clear-btn" onClick={handleClearCart}>Clear Cart</button>
              <button className="cart-modal__checkout-btn" onClick={handleCheckout}>Checkout</button>
            </div>
          </>
        )}
      </div>
    </Modal>
  );
};

export default CartModal;
