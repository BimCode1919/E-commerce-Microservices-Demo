import React from 'react';
import './ProductListAdmin.css';

const ProductListAdmin = ({ products }) => {
    if (!products || products.length === 0) {
        return <p>Không có sản phẩm nào để hiển thị.</p>;
    }

    return (
        <div className="product-list-admin-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Ảnh</th>
                        <th>Tên sản phẩm</th>
                        <th>Danh mục</th>
                        <th>Giá</th>
                        <th>Số lượng</th>
                        <th>Ngày tạo</th>
                        <th>Ngày cập nhật</th>
                    </tr>
                </thead>
                <tbody>
                    {products.map(product => (
                        <tr key={product.id}>
                            <td>{product.id}</td>
                            <td>
                                <img src={product.imageUrl} alt={product.name} className="product-thumb" />
                            </td>
                            <td>{product.name}</td>
                            <td>{product.category}</td>
                            <td>{product.price.toLocaleString('vi-VN')} VND</td>
                            <td>{product.quantity}</td>
                            <td>{product.createAt ? new Date(product.createAt).toLocaleDateString() : 'N/A'}</td>
                            <td>{product.updateAt ? new Date(product.updateAt).toLocaleDateString() : 'N/A'}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
};

export default ProductListAdmin;