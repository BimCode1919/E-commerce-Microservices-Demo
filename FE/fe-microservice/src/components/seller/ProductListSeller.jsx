// src/features/product/ProductListSeller.jsx
import React from 'react';
import './ProductListSeller.css'; // File CSS cần thiết kế lại cho phù hợp

const ProductListSeller = ({ products, onEdit, onDelete, onProductClick }) => {
    if (!products || products.length === 0) {
        return (
            <div className="empty-state">
                <p>⚠️ No products available to display.</p>
                <p>Click **"Add New Product"** to start creating your inventory.</p>
            </div>
        );
    }

    // Hàm định dạng ngày tháng
    const formatDate = (dateString) => {
        if (!dateString) return 'N/A';
        try {
            // BE trả về chuỗi ISO, cần chuyển sang Date object
            return new Date(dateString).toLocaleDateString('vi-VN');
        } catch {
            return 'Invalid Date';
        }
    };

    return (
        <div className="product-list-seller-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Image</th>
                        <th>Product Name</th>
                        <th>Category</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Created At</th>
                        <th>Updated At</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {products.map(product => (
                        <tr key={product.id}>
                            <td 
                                onClick={() => onProductClick(product)} 
                                style={{cursor: 'pointer', fontWeight: 'bold'}}
                                title="Click to view details"
                            >
                                {product.id}
                            </td>
                            <td>
                                <img src={product.imageUrl || '/default-thumb.jpg'} alt={product.name} className="product-thumb" />
                            </td>
                            <td>{product.name}</td>
                            <td>{product.category || 'N/A'}</td>
                            <td>
                                {/* Đảm bảo price là số để format */}
                                {Number(product.price).toLocaleString('vi-VN')} VND
                            </td>
                            <td>{product.quantity || 0}</td> 
                            <td>{formatDate(product.createAt)}</td>
                            <td>{formatDate(product.updateAt)}</td>
                            <td>
                                <button className="btn-edit" onClick={() => onEdit(product)}>Update</button>
                                <button className="btn-delete" onClick={() => onDelete(product.id)}>Delete</button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
};

export default ProductListSeller;