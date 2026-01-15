// 📂 src/context/CartContext.jsx
import React, { createContext, useContext, useState } from 'react';

const CartContext = createContext();

export const CartProvider = ({ children }) => {
  const [cartItems, setCartItems] = useState([]);
  const [showCartModal, setShowCartModal] = useState(false);

  const openCartModal = () => setShowCartModal(true);
  const closeCartModal = () => setShowCartModal(false);

  return (
    <CartContext.Provider value={{
      cartItems,
      setCartItems, // 👈 thêm để cập nhật từ API
      showCartModal,
      openCartModal,
      closeCartModal
    }}>
      {children}
    </CartContext.Provider>
  );
};

export const useCart = () => useContext(CartContext);
