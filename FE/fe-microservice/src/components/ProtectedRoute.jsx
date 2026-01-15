import React from 'react';
import { Navigate, Outlet, useLocation } from 'react-router-dom';
import { jwtDecode } from 'jwt-decode';

/**
 * Hàm chuẩn hóa vai trò. Trả về 'guest' nếu không tìm thấy.
 */
const normalizeRole = (rawRole) => {
    if (!rawRole) return 'guest'; 
    return String(rawRole).toLowerCase().replace('role_', '');
};

const ProtectedRoute = ({ allowedRoles }) => {
    const token = localStorage.getItem("token");
    const location = useLocation();
    let isAuthenticated = false;
    let userRole = 'guest';

    // 1. KIỂM TRA & GIẢI MÃ TOKEN ĐỂ LẤY VAI TRÒ
    if (token) {
        try {
            const decoded = jwtDecode(token);
            const currentTime = Date.now() / 1000;
            
            if (decoded.exp > currentTime) {
                isAuthenticated = true;

                let rawRole = null;
                
                // Truy cập cấu trúc lồng nhau: decoded.roles.role[0]
                if (decoded.roles && Array.isArray(decoded.roles.role)) {
                    rawRole = decoded.roles.role[0];
                }
                
                userRole = normalizeRole(rawRole); 

            } else {
                // Token hết hạn
                localStorage.removeItem("token");
            }
        } catch (error) {
            // Lỗi giải mã: token không hợp lệ
            console.error("JWT Decode Error:", error);
            localStorage.removeItem("token");
        }
    }

    // 2. Chưa đăng nhập
    if (!isAuthenticated) {
        return <Navigate to="/" state={{ from: location }} replace />; 
    }

    // 3. Không có vai trò phù hợp
    if (allowedRoles && !allowedRoles.includes(userRole)) { 
        console.warn(`Access Denied. User role: ${userRole}. Required roles: ${allowedRoles.join(', ')}`);
        return <Navigate to="/403" replace />; 
    }

    // 4. Cho phép truy cập
    return <Outlet />; 
};

export default ProtectedRoute;