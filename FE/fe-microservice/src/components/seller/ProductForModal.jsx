// src/features/product/ProductFormModal.jsx
import React, { useState, useEffect } from 'react';
import Modal from '../../components/common/Modal'; 
import './ProductFormModal.css';
// Ensure the Modal component exists at this path

const ProductFormModal = ({ show, onClose, onSubmit, productToEdit }) => {
    const initialState = {
        name: '',
        price: 0,
        description: '',
        imageUrl: '',
        category: '',
        quantity: 0, 
    };

    const [formData, setFormData] = useState(initialState);
    const [loading, setLoading] = useState(false);

    // Load data when a product needs to be edited
    useEffect(() => {
        if (productToEdit) {
            setFormData({
                // Use nullish coalescing (||) to prevent undefined errors
                name: productToEdit.name || '',
                price: productToEdit.price || 0,
                description: productToEdit.description || '',
                imageUrl: productToEdit.imageUrl || '',
                category: productToEdit.category || '',
                quantity: productToEdit.quantity || 0,
            });
        } else {
            setFormData(initialState); // Reset form when in Add New mode
        }
    }, [productToEdit, show]); 

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData(prev => ({
            ...prev,
            // Convert numeric values to Number type
            [name]: name === 'price' || name === 'quantity' ? Number(value) : value,
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        try {
            await onSubmit(formData); // Call the submit function from the parent component
            onClose(); // Close the modal after successful submission
        } catch (error) {
            // Error handling is primarily done in the parent component's onSubmit, just log here
            console.error("Form submission failed:", error);
        } finally {
            setLoading(false);
        }
    };

    const title = productToEdit ? 'Edit Product Information' : 'Add New Product';

    return (
        <Modal show={show} onClose={onClose}>
            <div className="product-form-modal">
                <h2>{title}</h2>
                <form onSubmit={handleSubmit}>
                    <label>Product Name:</label>
                    <input type="text" name="name" value={formData.name} onChange={handleChange} required />

                    <label>Price (VND):</label>
                    <input type="number" name="price" value={formData.price} onChange={handleChange} required min="0" />

                    <label>Stock Quantity:</label> 
                    <input type="number" name="quantity" value={formData.quantity} onChange={handleChange} required min="0" />

                    <label>Category:</label>
                    <input type="text" name="category" value={formData.category} onChange={handleChange} />
                    
                    <label>Image URL:</label>
                    <input type="url" name="imageUrl" value={formData.imageUrl} onChange={handleChange} />

                    <label>Description:</label>
                    <textarea name="description" value={formData.description} onChange={handleChange}></textarea>

                    <div className="form-actions">
                        <button type="submit" disabled={loading}>
                            {loading ? 'Processing...' : (productToEdit ? 'Save Changes' : 'Create Product')}
                        </button>
                        <button type="button" onClick={onClose} className="btn-cancel" disabled={loading}>Cancel</button>
                    </div>
                </form>
            </div>
        </Modal>
    );
};

export default ProductFormModal;