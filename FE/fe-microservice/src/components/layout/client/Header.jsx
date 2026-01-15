import React from 'react';
import './Header.css';
import logo from '../../../assets/logo.png';
import { FaShoppingCart } from 'react-icons/fa';
import { useAuth } from '../../../context/AuthContext'; // Import useAuth

const Header = () => {
  const { handleOpenModal } = useAuth(); // Get the function from context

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
          <a href="/">
            <img src={logo} alt="E-commerce Logo" className="logo" />
          </a>
        </div>
        <nav className="header__nav">
          <ul>
            <li><a href="/products">Products</a></li>
            <li>
              <a href="#contact" onClick={handleScrollToFooter}>About Us</a>
            </li>
            <li>
              <a href="#contact" onClick={handleScrollToFooter}>Contact</a>
            </li>
          </ul>
        </nav>
        <div className="header__actions">
          <a href="#" className="cart-icon">
            <FaShoppingCart size={20} color="#555" />
          </a>
          {/* Use the function from context */}
          <button className="login-button" onClick={handleOpenModal}>Account</button>
        </div>
      </div>
    </header>
  );
};

export default Header;