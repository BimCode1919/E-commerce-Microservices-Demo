import React, { useState } from "react";
import { register } from "../../api/AuthApi";

const RegisterForm = () => {
  const [form, setForm] = useState({
    phoneNumber: "",
    password: "",
    confirmPassword: "",
    firstName: "",
    lastName: "",
    email: "",
    address: "",
  });

  const [message, setMessage] = useState("");

  const handleChange = (e) => {
    setForm({ ...form, [e.target.id]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setMessage("");

    if (form.password !== form.confirmPassword) {
      setMessage("❌ Passwords do not match!");
      return;
    }

    try {
      await register({
        phoneNumber: form.phoneNumber,
        password: form.password,
        firstName: form.firstName,
        lastName: form.lastName,
        email: form.email,
        address: form.address,
      });
      setMessage("✅ Registration successful! You can now login.");
    } catch (err) {
      setMessage(err.response?.data?.message || "❌ Registration failed");
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      {/* Phone */}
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

      {/* Password */}
      <div className="form-group">
        <label htmlFor="password">Password</label>
        <input
          type="password"
          id="password"
          placeholder="Create a password"
          value={form.password}
          onChange={handleChange}
        />
      </div>

      {/* Confirm Password */}
      <div className="form-group">
        <label htmlFor="confirmPassword">Confirm Password</label>
        <input
          type="password"
          id="confirmPassword"
          placeholder="Re-enter your password"
          value={form.confirmPassword}
          onChange={handleChange}
        />
      </div>

      {/* First Name */}
      <div className="form-group">
        <label htmlFor="firstName">First Name</label>
        <input
          type="text"
          id="firstName"
          placeholder="Enter your first name"
          value={form.firstName}
          onChange={handleChange}
        />
      </div>

      {/* Last Name */}
      <div className="form-group">
        <label htmlFor="lastName">Last Name</label>
        <input
          type="text"
          id="lastName"
          placeholder="Enter your last name"
          value={form.lastName}
          onChange={handleChange}
        />
      </div>

      {/* Email */}
      <div className="form-group">
        <label htmlFor="email">Email</label>
        <input
          type="email"
          id="email"
          placeholder="Enter your email"
          value={form.email}
          onChange={handleChange}
        />
      </div>

      {/* Address */}
      <div className="form-group">
        <label htmlFor="address">Address</label>
        <input
          type="text"
          id="address"
          placeholder="Enter your address"
          value={form.address}
          onChange={handleChange}
        />
      </div>

      <button type="submit" className="auth-button">Register</button>
      {message && <p>{message}</p>}

      <p className="auth-separator">or</p>
      <button type="button" className="social-button gg">Register with Google</button>
      <button type="button" className="social-button fb">Register with Facebook</button>
    </form>
  );
};

export default RegisterForm;
