import React from 'react';
import ProductCard from './ProductCard';
import './products.css';

const ProductList = ({ products, onProductClick }) => {
  // Kiểm tra an toàn: đảm bảo products là mảng trước khi dùng .length hoặc .map
  if (!Array.isArray(products) || products.length === 0) {
    return <div className="no-products-found">Products not found.</div>;
  }

  return (
    <div className="product-list">
      {products.map(product => (
        <ProductCard key={product.id} product={product} onProductClick={onProductClick} />
      ))}
    </div>
  );
};

export default ProductList;
