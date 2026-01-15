// 📂 src/components/product/ProductShowcase.jsx
import React from 'react';
import './product-showcase.css';
import { useCartHandler } from '../../hooks/handleAddToCart';

const ProductShowcase = ({ products }) => {
  const { handleAddToCart } = useCartHandler();

  if (!products || products.length === 0) {
    return <p>No products available.</p>;
  }

  return (
    <div className="product-showcase">
      {products.map((product, index) => {
        const price = Number(product.price);
        const quantity = Number(product.quantity);

        return (
          <div
            key={product.id}
            className={`product-showcase__item ${index % 2 === 0 ? 'even-row' : 'odd-row'}`}
          >
            <div className="product-showcase__image-container">
              <img
                src={product.imageUrl || '/default-product.jpg'}
                alt={product.name}
                className="product-showcase__image"
              />
            </div>
            <div className="product-showcase__details">
              <h3 className="showcase-title">{product.name}</h3>
              <p className="showcase-price">
                {isNaN(price) ? 'N/A' : price.toLocaleString('en-US')} VND
              </p>
              <p className="showcase-description">{product.description}</p>
              <p className="showcase-category">Category: {product.category}</p>
              <p className="showcase-stock">In Stock: {isNaN(quantity) ? 'N/A' : quantity}</p>
              <button
                className="showcase-add-to-cart-btn"
                onClick={() => handleAddToCart(product)}
              >
                Add to Cart
              </button>
            </div>
          </div>
        );
      })}
    </div>
  );
};

export default ProductShowcase;
