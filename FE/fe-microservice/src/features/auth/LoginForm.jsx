import React, { useState } from "react";
import { useNavigate } from 'react-router-dom';
import { jwtDecode } from 'jwt-decode';
import { login } from "../../api/AuthApi";
import { useAuth } from '../../context/AuthContext'; 


const LoginForm = () => {
    const [form, setForm] = useState({ phoneNumber: "", password: "" });
    const [error, setError] = useState("");
    const navigate = useNavigate();
    const { handleCloseModal } = useAuth();

    const handleChange = (e) => {
        setForm({ ...form, [e.target.id]: e.target.value });
    };

    const normalizeRole = (rawRole) => {
        if (!rawRole) return 'user';
        return String(rawRole).toLowerCase().replace('role_', ''); 
    }

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        try {
            const res = await login(form);
            const jwtToken = res.data.data.access_token;
            
            localStorage.setItem("token", jwtToken);
            
            const decoded = jwtDecode(jwtToken);
            
            // Truy cập cấu trúc lồng nhau: decoded.roles.role[0]
            let rawRole = null;
            if (decoded.roles && Array.isArray(decoded.roles.role) && decoded.roles.role.length > 0) {
                rawRole = decoded.roles.role[0];
            }

            const normalizedRole = normalizeRole(rawRole);

            alert("✅ Login successful!");
            
            let targetPath = '/';
            
            if (normalizedRole === 'admin') {
                targetPath = '/admin';
            } else if (normalizedRole === 'seller') {
                targetPath = '/seller';
            } else if (normalizedRole === 'user') {
                targetPath = '/user';
            }
            
            handleCloseModal(); 
            
            // Chuyển hướng bắt buộc (tải lại trang)
            window.location.href = targetPath; 
            return;

        } catch (err) {
            setError(err.response?.data?.message || "❌ Login failed");
        }
    };

    return (
        <form onSubmit={handleSubmit}>
            <div className="form-group">
                <label htmlFor="phoneNumber">Phone Number</label>
                <input
                    type="text"
                    id="phoneNumber"
                    placeholder="Enter your phone number"
                    value={form.phoneNumber}
                    onChange={handleChange}
                />
            </div>
            <div className="form-group">
                <label htmlFor="password">Password</label>
                <input
                    type="password"
                    id="password"
                    placeholder="Enter your password"
                    value={form.password}
                    onChange={handleChange}
                />
            </div>
            <button type="submit" className="auth-button">Login</button>
            {error && <p style={{ color: "red" }}>{error}</p>}

            <p className="auth-separator">or</p>
            <button type="button" className="social-button gg">Login with Google</button>
            <button type="button" className="social-button fb">Login with Facebook</button>
        </form>
    );
};

export default LoginForm;