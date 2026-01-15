import React from 'react';
import '../../styles/admin/main.css';

const AdminDashboard = () => {
  return (
    <div>
      <h1 className="dashboard-title">Tổng quan</h1>
      <div className="dashboard-content">
        <p>Đây là trang hiển thị các thống kê và số liệu.</p>
        {/* Thêm các biểu đồ, số liệu thống kê ở đây */}
      </div>
    </div>
  );
};

export default AdminDashboard;