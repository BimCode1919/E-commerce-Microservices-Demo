import React from 'react';

const ProductCard = ({ product, onProductClick }) => {
  // Đảm bảo giá và số lượng là số
  const price = Number(product.price);
  const quantity = Number(product.quantity);

  return (
    <div className="product-card" onClick={() => onProductClick(product)}>
      {/* Nếu không có imageUrl, dùng ảnh mặc định */}
      <img src={product.imageUrl || '/default-product.jpg'} alt={product.name} className="product-card__image" />
      <div className="product-card__info">
        <h3 className="product-card__name">{product.name}</h3>
        {/* Kiểm tra giá trị hợp lệ trước khi gọi toLocaleString */}
        <p className="product-card__price">
          {isNaN(price) ? 'N/A' : price.toLocaleString('vi-VN')} VND
        </p>
        <p className="product-card__quantity">Stock: {isNaN(quantity) ? 'N/A' : quantity}</p>
      </div>
    </div>
  );
};

export default ProductCard;
