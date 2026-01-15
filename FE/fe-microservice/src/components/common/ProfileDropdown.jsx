import React, { useState } from 'react';
import { FaUserCircle, FaSignOutAlt, FaRegUserCircle } from 'react-icons/fa';
import { useNavigate } from 'react-router-dom';

const ProfileDropdown = () => {
    const [isOpen, setIsOpen] = useState(false);
    const navigate = useNavigate();

    const handleLogout = () => {
        // Xóa token và đặt lại trạng thái đăng xuất
        localStorage.removeItem("token");
        alert("Bạn đã đăng xuất thành công!");
        
        // Tải lại trang và chuyển hướng cưỡng bức về trang chủ
        window.location.href = '/'; 
    };

    return (
        <div className="profile-dropdown-container">
            {/* 1. Icon đại diện cho User (dùng FaUserCircle) */}
            <button 
                className="profile-icon" 
                onClick={() => setIsOpen(!isOpen)}
                aria-expanded={isOpen}
            >
                <FaUserCircle size={24} color="#555" />
            </button>

            {/* 2. Menu sổ xuống */}
            {isOpen && (
                <div className="dropdown-menu">
                    {/* Mục Profile */}
                    <button 
                        className="menu-item" 
                        onClick={() => {
                            setIsOpen(false);
                            navigate('/user/profile'); // Chuyển đến trang Profile
                        }}
                    >
                        <FaRegUserCircle className="menu-icon" /> Profile
                    </button>
                    
                    {/* Mục Logout */}
                    <button 
                        className="menu-item logout" 
                        onClick={handleLogout}
                    >
                        <FaSignOutAlt className="menu-icon" /> Logout
                    </button>
                </div>
            )}
        </div>
    );
};

export default ProfileDropdown;