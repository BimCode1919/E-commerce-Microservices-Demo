import React, { useState, useEffect } from 'react';
// KHÔNG CẦN import { useAuth } từ AuthContext nữa vì đã đăng nhập
import { getProducts } from '../../api/productApi'; 
import ProductShowcase from '../../features/products/ProductShowcase'; 
// Import ProductFetcher và Modal nếu bạn muốn hiển thị toàn bộ danh sách sản phẩm như ProductPage
import ProductFetcher from '../../features/products/ProductFetcher';
import ProductDetailModal from '../../features/products/ProductDetailModal';

const MemberDashboardPage = () => {
    // === Logic hiển thị sản phẩm nổi bật (Tái sử dụng từ HomePage) ===
    const [featuredProducts, setFeaturedProducts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    // === Logic xem chi tiết sản phẩm (Tái sử dụng từ ProductPage) ===
    const [showProductModal, setShowProductModal] = useState(false);
    const [selectedProduct, setSelectedProduct] = useState(null);
    const [page, setPage] = useState(0); // Dùng cho phần hiển thị ProductFetcher nếu cần

    // Effect để gọi API sản phẩm nổi bật
    useEffect(() => {
        const fetchFeaturedProducts = async () => {
            setLoading(true);
            setError(null);
            try {
                // Lấy 10 sản phẩm đầu tiên (page=0, size=10)
                const data = await getProducts(0, 10);
                setFeaturedProducts(data); 
            } catch (err) {
                console.error("Error fetching featured products:", err);
                setError(err);
            } finally {
                setLoading(false);
            }
        };

        fetchFeaturedProducts();
    }, []);

    // Xử lý xem chi tiết sản phẩm
    const handleProductClick = (product) => {
        setSelectedProduct(product);
        setShowProductModal(true);
    };

    const handleCloseProductModal = () => {
        setSelectedProduct(null);
        setShowProductModal(false);
    };


    // === HIỂN THỊ TRẠNG THÁI (LOADING/ERROR) ===
    if (loading) {
        return (
            <div className="homepage-content text-center py-10">
                <p className="text-xl text-blue-500">Loading dashboard...</p>
            </div>
        );
    }

    if (error) {
        return (
            <div className="homepage-content text-center py-10">
                <p className="text-xl text-red-500">Error: {error.message}</p>
            </div>
        );
    }
    
    // === RENDER DASHBOARD NỘI DUNG ===
    return (
        <div className="member-dashboard-content p-4 md:p-8">
            <h1 style={{ textAlign: 'center', color: '#034FBF', fontFamily: 'Arial, sans-serif' }}>
                Chào mừng trở lại!
            </h1>

            {/* Mục 1: Sản phẩm nổi bật (Giống HomePage) */}
            <section className="my-10">
                <h2 style={{ textAlign: 'center', color: '#555', fontFamily: 'Arial, sans-serif' }}>Special Product</h2>
                {featuredProducts.length > 0 ? (
                    <ProductShowcase products={featuredProducts} onProductClick={handleProductClick} />
                ) : (
                    <p className="text-center text-gray-500">Products not found.</p>
                )}
            </section>
            
            <hr className="my-8" />

            {/* Mục 2: Danh sách đầy đủ sản phẩm (Giống ProductPage) */}
            <section className="my-10">
                <h2 style={{ textAlign: 'center', color: '#555', fontFamily: 'Arial, sans-serif' }}>More Products</h2>
                <ProductFetcher page={page} onProductClick={handleProductClick} />
                <div style={{ textAlign: 'center', marginTop: '2rem' }}>
                    <button 
                        onClick={() => setPage((prev) => Math.max(prev - 1, 0))}
                        className="px-4 py-2 border rounded"
                    >
                        Previous
                    </button>
                    <span style={{ margin: '0 1rem' }}>Page {page + 1}</span>
                    <button 
                        onClick={() => setPage((prev) => prev + 1)}
                        className="px-4 py-2 border rounded"
                    >
                        Next
                    </button>
                </div>
            </section>

            {/* Modal Chi tiết Sản phẩm */}
            <ProductDetailModal
                show={showProductModal}
                onClose={handleCloseProductModal}
                product={selectedProduct}
            />
        </div>
    );
};

export default MemberDashboardPage;