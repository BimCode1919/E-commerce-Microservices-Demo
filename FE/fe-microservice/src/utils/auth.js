// 📂 src/utils/auth.js
// Giúp kiểm tra trạng thái đăng nhập mà không cần Context
export const isAuthenticated = () => {
    return !!localStorage.getItem("token");
};
// Nếu bạn cần userId, dùng getUserIdFromToken như đã hướng dẫn.