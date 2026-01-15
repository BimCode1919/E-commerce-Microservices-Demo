import React, { useState } from 'react';
import ProductFetcher from '../../features/products/ProductFetcher';
import ProductDetailModal from '../../features/products/ProductDetailModal';

const ProductPage = () => {
  const [showProductModal, setShowProductModal] = useState(false);
  const [selectedProduct, setSelectedProduct] = useState(null);
  const [page, setPage] = useState(0);

  const handleProductClick = (product) => {
    setSelectedProduct(product);
    setShowProductModal(true);
  };

  const handleCloseProductModal = () => {
    setSelectedProduct(null);
    setShowProductModal(false);
  };

  return (
    <div>
      <h2 style={{ textAlign: 'center', color: '#034FBF', fontFamily: 'Arial, sans-serif' }}>Product List</h2>
      <ProductFetcher page={page} onProductClick={handleProductClick} />
      <div style={{ textAlign: 'center', marginTop: '2rem' }}>
        <button onClick={() => setPage((prev) => Math.max(prev - 1, 0))}>Previous</button>
        <span style={{ margin: '0 1rem' }}>Page {page + 1}</span>
        <button onClick={() => setPage((prev) => prev + 1)}>Next</button>
      </div>
      <ProductDetailModal
        show={showProductModal}
        onClose={handleCloseProductModal}
        product={selectedProduct}
      />
    </div>
  );
};

export default ProductPage;
