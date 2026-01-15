import React, { useState, useEffect } from 'react';
import { useAuth } from '../../context/AuthContext';
import { getProducts } from '../../api/productApi'; 
import ProductShowcase from '../../features/products/ProductShowcase'; 

const HomePage = () => {
    const { handleOpenModal } = useAuth();
    
    // State để lưu trữ sản phẩm nổi bật
    const [featuredProducts, setFeaturedProducts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    // Effect để gọi API khi component được mount
    useEffect(() => {
        const fetchFeaturedProducts = async () => {
            setLoading(true);
            setError(null);
            try {
                // Lấy 10 sản phẩm đầu tiên (page=0, size=10) để làm nổi bật
                const data = await getProducts(0, 10);
                
                // data đã là mảng content[] nhờ vào việc sửa đổi productApi.js
                setFeaturedProducts(data); 

            } catch (err) {
                console.error("Error fetching featured products:", err);
                setError(err);
            } finally {
                setLoading(false);
            }
        };

        fetchFeaturedProducts();
    }, []); // Chỉ chạy một lần khi component mount

    // Hiển thị trạng thái tải và lỗi
    if (loading) {
        return (
            <div className="homepage-content text-center py-10">
                <p className="text-xl text-blue-500">Loading products...</p>
            </div>
        );
    }

    if (error) {
        return (
            <div className="homepage-content text-center py-10">
                <p className="text-xl text-red-500">Error loading: {error.message}</p>
            </div>
        );
    }
    
    // Nếu không có sản phẩm nào
    if (featuredProducts.length === 0) {
        return (
            <div className="homepage-content text-center py-10">
                <p className="text-xl text-gray-500">Products not found.</p>
            </div>
        );
    }

    return (
        <div className="homepage-content p-4 md:p-8">
            <section className="my-10">
                <h2 style={{ textAlign: 'center', color: '#034FBF', fontFamily: 'Arial, sans-serif' }}>Featured Products</h2>
                <ProductShowcase products={featuredProducts} />
            </section>
        </div>
    );
};

export default HomePage;
