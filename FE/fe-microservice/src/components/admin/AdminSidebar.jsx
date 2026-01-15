import React from 'react';
import { Link } from 'react-router-dom';
import '../../styles/admin/sidebar.css';
import { FaUserCircle, FaTachometerAlt, FaStore, FaChartLine } from 'react-icons/fa';
import logo from '../../assets/logo.png';

const AdminSidebar = () => {
  return (
    <div className="admin-sidebar">
      <div className="sidebar-logo-container">
        <a href="/admin">
          <img src={logo} alt="Logo" className="sidebar-logo" />
        </a>

      </div>
      <div className="admin-info">
        <FaUserCircle className="admin-avatar" />
        <span className="admin-name">Admin Name</span>
      </div>
      <ul className="sidebar-menu">
        <li>
          <Link to="/admin" className="sidebar-item">
            <FaTachometerAlt className="sidebar-icon" /> Dashboard
          </Link>
        </li>
        <li>
          <Link to="/admin/users" className="sidebar-item">
            <FaStore className="sidebar-icon" /> User
          </Link>
        </li>
      </ul>
    </div>
  );
};

export default AdminSidebar;