import React from 'react';
import '../../styles/admin/main.css';

const AdminUser = () => {
  return (
    <div>
      <h1 className="dashboard-title">Quản lý user</h1>
      <div className="dashboard-content">
        <p>Đây là trang hiển thị danh sách các users.</p>
        {/* Thêm danh sách đơn hàng ở đây */}
      </div>
    </div>
  );
};

export default AdminUser;