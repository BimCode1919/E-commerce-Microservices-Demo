import React from 'react';
import './Footer.css'; 

const Footer = () => {
  return (
    <footer id="contact" className="footer">
      <div className="container">
        <div className="footer__column">
          <h3>About Us</h3>
          <p>
            Our store specializes in providing high-quality products at affordable prices.
          </p>
        </div>
        <div className="footer__column">
          <h3>Useful Links</h3>
          <ul>
            <li><a href="/about">About</a></li>
            <li><a href="/contact">Contact</a></li>
            <li><a href="/faq">FAQ</a></li>
          </ul>
        </div>
        <div className="footer__column">
          <h3>Follow Us</h3>
          <ul>
            <li><a href="#">Facebook</a></li>
            <li><a href="#">Instagram</a></li>
            <li><a href="#">Twitter</a></li>
          </ul>
        </div>
      </div>
      <div className="footer__bottom">
        <p>&copy; {new Date().getFullYear()} E-Commerce Demo. All rights reserved.</p>
      </div>
    </footer>
  );
};

export default Footer;