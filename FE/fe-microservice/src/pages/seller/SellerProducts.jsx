// src/pages/seller/ProductSellerPage.jsx
import React, { useState, useEffect, useCallback } from 'react';
import ProductListSeller from '../../components/seller/ProductListSeller';
import ProductFormModal from '../../components/seller/ProductForModal';
import ProductDetailModal from '../../features/products/ProductDetailModal';
import styles from './SellerProducts.module.css'; // Importing CSS Module styles
import { 
    getProducts, 
    createProduct, 
    updateProduct, 
    deleteProduct 
} from '../../api/productApi';

const PRODUCT_PAGE_SIZE = 10; // Default page size

const ProductSellerPage = () => {
    // === 1. Data & UI State Management ===
    const [products, setProducts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [page, setPage] = useState(0); 

    const [showFormModal, setShowFormModal] = useState(false);
    const [productToEdit, setProductToEdit] = useState(null); 

    const [showDetailModal, setShowDetailModal] = useState(false);
    const [selectedProduct, setSelectedProduct] = useState(null);

    // === 2. Data Fetching Logic ===
    const fetchProducts = useCallback(async (currentPage = page) => {
        setLoading(true);
        setError(null);
        try {
            // getProducts(page, size) returns the content array
            const productsArray = await getProducts(currentPage, PRODUCT_PAGE_SIZE); 
            setProducts(productsArray);
        } catch (err) {
            console.error("Error fetching products:", err);
            // Handle 403 (Forbidden) error if token expires
            setError(err);
            setProducts([]);
        } finally {
            setLoading(false);
        }
    }, [page]); // Dependency: page

    useEffect(() => {
        fetchProducts();
    }, [fetchProducts]);

    // === 3. CRUD Handlers Logic ===

    // A. Create/Update Product
    const handleFormSubmit = async (productData) => {
        // This function is called from ProductFormModal, which handles its own loading state
        try {
            if (productToEdit) {
                // Update Product
                await updateProduct(productToEdit.id, productData);
                alert(`Product "${productData.name}" updated successfully! ✅`);
            } else {
                // Create Product
                await createProduct(productData);
                alert(`Product "${productData.name}" created successfully! ✨`);
            }
            // After success, re-fetch data, navigate to page 0 if a new product was created
            await fetchProducts(productToEdit ? page : 0); 
            setPage(productToEdit ? page : 0);
        } catch (err) {
            // Catch 401/403 errors from custom Axios
            alert(`Error ${productToEdit ? 'updating' : 'creating'} product: ${err.message || 'Connection/Permission Error'}`);
            throw err; // Re-throw error so ProductFormModal can handle it
        }
    };

    // B. Delete Product
    const handleDelete = async (productId) => {
        if (!window.confirm(`Are you sure you want to delete product ID: ${productId}?`)) {
            return;
        }

        setLoading(true);
        try {
            await deleteProduct(productId);
            alert(`Product ID: ${productId} deleted successfully! 🗑️`);
            
            // Re-fetch to update the list
            await fetchProducts(page); 
        } catch (err) {
            alert(`Error deleting product: ${err.message || 'Connection/Permission Error'}`);
        } finally {
            setLoading(false);
        }
    };

    // C. Open Edit Form
    const handleEdit = (product) => {
        setProductToEdit(product);
        setShowFormModal(true);
    };

    // D. Open Add Product Form
    const handleAddProduct = () => {
        setProductToEdit(null); // Ensure it's in Create mode
        setShowFormModal(true);
    };

    // E. Open Product Detail Modal
    const handleProductClick = (product) => {
        setSelectedProduct(product);
        setShowDetailModal(true);
    };

    // === 4. UI Rendering ===

    return (
        // Using CSS Module class name
        <div className={styles['seller-dashboard-page']}> 
            <header className={styles['dashboard-header']}>
                <h1>Seller Product Management 🛒</h1>
                <button className={styles['btn-primary']} onClick={handleAddProduct}>
                    + Add New Product
                </button>
            </header>
            
            <hr />

            {loading && products.length === 0 && <div className={styles['loading-state']}>Loading products...</div>}
            {error && products.length === 0 && <div className={styles['error-state']}>Error: {error.message}. Please check permissions or API connection.</div>}
            
            {loading && products.length > 0 && <div className={styles['updating-state']}>Updating list...</div>}

            <ProductListSeller
                products={products}
                onEdit={handleEdit}
                onDelete={handleDelete}
                onProductClick={handleProductClick} 
            />

            {/* Basic Pagination */}
            <div className={styles.pagination}>
                <button 
                    onClick={() => setPage(p => Math.max(0, p - 1))} 
                    disabled={page === 0 || loading}
                >
                    &lt; Previous Page
                </button>
                <span>Page **{page + 1}**</span>
                <button 
                    onClick={() => setPage(p => p + 1)}
                    // Assume if the returned product count is less than the size, we're on the last page
                    disabled={products.length < PRODUCT_PAGE_SIZE || loading} 
                >
                    Next Page &gt;
                </button>
            </div>
            
            {/* Add/Edit Modal */}
            <ProductFormModal
                show={showFormModal}
                onClose={() => {
                    setShowFormModal(false);
                    setProductToEdit(null); // Reset on close
                }}
                onSubmit={handleFormSubmit}
                productToEdit={productToEdit}
            />

            {/* Product Detail Modal */}
            <ProductDetailModal
                show={showDetailModal}
                onClose={() => setShowDetailModal(false)}
                product={selectedProduct}
            />
        </div>
    );
};

export default ProductSellerPage;