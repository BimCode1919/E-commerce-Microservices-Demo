import React from 'react';
import AdminSidebar from '../../admin/AdminSidebar';
import '../../../styles/admin/main.css';
import { Outlet } from 'react-router-dom';

const AdminLayout = ({ children }) => {

    const handleLogout = () => {
        localStorage.removeItem("token");
        
        alert("Bạn đã đăng xuất thành công!");
        
        window.location.href = '/'; 
    };

    return (
        <div className="admin-page-layout">
            <AdminSidebar />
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