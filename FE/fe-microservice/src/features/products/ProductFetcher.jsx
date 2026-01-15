import React, { useState, useEffect } from 'react';
import ProductList from './ProductList';
import { getProducts } from '../../api/productApi';

const ProductFetcher = ({ page, onProductClick }) => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const fetchProducts = async () => {
      setLoading(true);
      setError(null); // Reset lỗi
      try {
        // Hàm getProducts hiện tại đã trả về mảng sản phẩm (.content)
        const productsArray = await getProducts(page, 10); 
        setProducts(productsArray);
      } catch (error) {
        console.error("Error fetching products:", error);
        setError(error);
        setProducts([]); // Đặt lại mảng sản phẩm thành rỗng khi có lỗi
      } finally {
        setLoading(false);
      }
    };
    fetchProducts();
  }, [page]);

  if (loading) return <div className="loading-state">Loading products...</div>;
  if (error) return <div className="error-state">Error: {error.message}</div>;

  return (
    <div className="product-list-container">
      <ProductList products={products} onProductClick={onProductClick} />
    </div>
  );
};

export default ProductFetcher;
