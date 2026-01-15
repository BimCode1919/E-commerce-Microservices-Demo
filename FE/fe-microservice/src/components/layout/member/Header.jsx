// 📂 src/components/layout/member/MemberHeader.jsx
import React from 'react';
import './Header.css'; 
import logo from '../../../assets/logo.png';
import { FaShoppingCart } from 'react-icons/fa';
import ProfileDropdown from '../../common/ProfileDropdown'; 
import { useCart } from '../../../context/CartContext';
import { Link } from 'react-router-dom';

const MemberHeader = () => {
  const { cartItems, openCartModal } = useCart();
  const totalQuantity = cartItems.reduce((sum, item) => sum + item.quantity, 0);

  const handleScrollToFooter = (e) => {
    e.preventDefault();
    const footerElement = document.getElementById('contact');
    if (footerElement) {
      footerElement.scrollIntoView({
        behavior: 'smooth',
        block: 'start',
      });
    }
  };

  return (
    <header className="header">
      <div className="container">
        <div className="header__logo">
          <a href="/user">
            <img src={logo} alt="E-commerce Logo" className="logo" />
          </a>
        </div>
        <nav className="header__nav">
          <ul>
            <li><a href="/user/products">Products</a></li>
            <li><Link to="/user/orders">My Orders</Link></li>
            <li><a href="#contact" onClick={handleScrollToFooter}>Contact & About Us</a></li>
          </ul>
        </nav>
        <div className="header__actions">
          <button className="cart-icon" onClick={openCartModal}>
            <FaShoppingCart size={20} color="#555" />
            {totalQuantity > 0 && (
              <span className="cart-count">{totalQuantity}</span>
            )}
          </button>
          <ProfileDropdown />
        </div>
      </div>
    </header>
  );
};

export default MemberHeader;
