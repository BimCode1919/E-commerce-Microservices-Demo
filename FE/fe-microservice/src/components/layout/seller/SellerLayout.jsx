import React from 'react';
import SellerSidebar from '../../seller/SellerSidebar';
import '../../../styles/admin/main.css';
import { Outlet } from 'react-router-dom';

const AdminLayout = ({ children }) => {

    const handleLogout = () => {
        localStorage.removeItem("token");
        
        alert("Logout success!");
        
        window.location.href = '/'; 
    };

    return (
        <div className="admin-page-layout">
            <SellerSidebar />
            <div className="admin-content-wrapper">
                <header className="admin-header">
                    <div className="header-actions">
                        {/* Gán hàm handleLogout vào nút */}
                        <button 
                            className="logout-button"
                            onClick={handleLogout}
                        >
                            Logout
                        </button>
                    </div>
                </header>
                <main className="admin-main">
                    <Outlet />
                </main>
            </div>
        </div>
    );
};

export default AdminLayout;