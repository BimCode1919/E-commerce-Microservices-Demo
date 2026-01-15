import { jwtDecode } from 'jwt-decode';

export const getAuthHeaders = () => {
  const token = localStorage.getItem("token");
  if (!token) return {};

  try {
    const decoded = jwtDecode(token);
    return {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${token}` // ✅ Gateway sẽ tự decode và gắn X-User-Name, X-Roles
    };
  } catch (err) {
    console.error("Token decode failed:", err);
    return {};
  }
};
