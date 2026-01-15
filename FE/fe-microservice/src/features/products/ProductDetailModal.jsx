import React from 'react';
import Modal from '../../components/common/Modal'
import { useCartHandler } from '../../hooks/handleAddToCart';

const ProductDetailModal = ({ show, onClose, product }) => {
  const { handleAddToCart } = useCartHandler();

  if (!product) return null;

  const price = Number(product.price);
  const quantity = Number(product.quantity);

  return (
    <Modal show={show} onClose={onClose}>
      <div className="product-detail">
        <img src={product.imageUrl || '/default-product.jpg'} alt={product.name} className="product-detail__image" />
        <div className="product-detail__info">
          <h2>{product.name}</h2>
          <p className="product-detail__price">
            {isNaN(price) ? 'N/A' : price.toLocaleString('vi-VN')} VND
          </p>
          <p className="product-detail__desc">{product.description}</p>
          <p className="product-detail__category">Category: {product.category}</p>
          <p className="product-detail__quantity">Available: {isNaN(quantity) ? 'N/A' : quantity}</p>
          <button
            className="add-to-cart-button"
            onClick={() => handleAddToCart(product)}
          >
            Add to Cart
          </button>
        </div>
      </div>
    </Modal>
  );
};
export default ProductDetailModal;
