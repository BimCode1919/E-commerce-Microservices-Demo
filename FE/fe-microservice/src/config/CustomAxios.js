import axios from "axios";

const baseUrl = 'http://localhost:8085/';
const api = axios.create({ baseURL: baseUrl });

api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) config.headers['Authorization'] = `Bearer ${token}`;
  return config;
}, (error) => Promise.reject(error));

api.interceptors.response.use(
  (response) => response,
  async (error) => {
    const originalRequest = error.config;

    // Nếu 401 và chưa retry -> refresh token
    if (error.response?.status === 401 && !originalRequest._retry) {
      originalRequest._retry = true;

      try {
        const res = await axios.post(`${baseUrl}iam-service/auth/refresh`, {}, {
          withCredentials: true,
        });

        const newToken = res.data.access_token;
        if (newToken) {
          localStorage.setItem("token", newToken);
          api.defaults.headers.common["Authorization"] = `Bearer ${newToken}`;
          originalRequest.headers["Authorization"] = `Bearer ${newToken}`;
        }

        // Gọi lại request cũ với token mới
        return api(originalRequest);
      } catch (refreshErr) {
        // Nếu refresh fail -> logout
        localStorage.removeItem("token");
        window.location.href = "/login";
        return Promise.reject(refreshErr);
      }
    }

    return Promise.reject(error);
  }
);
export default api;
