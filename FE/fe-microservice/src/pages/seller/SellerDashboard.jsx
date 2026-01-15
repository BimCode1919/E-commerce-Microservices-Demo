import React, { useEffect, useState } from 'react';
import '../../styles/admin/main.css';
import StatsCard from './StatsCard';
import { getStats } from '../../api/statisticApi';

const AdminDashboard = () => {
  const [stats, setStats] = useState({
    totalOrders: 0,
    revenue: 0,
    lastUpdated: null,
  });

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const response = await getStats();     
        const statsData = response.data.data;  
        setStats(statsData);
      } catch (err) {
        console.error("Lỗi khi fetch stats:", err);
      }
    };

    fetchStats();
  }, []);

  return (
    <div>
      <h1 className="dashboard-title">Tổng quan</h1>
      <div className="dashboard-content">
        <StatsCard
          title="Tổng đơn hàng"
          value={stats.totalOrders}
          lastUpdated={stats.lastUpdated}
        />
        <StatsCard
          title="Doanh thu"
          value={`${stats.revenue} $`}
          lastUpdated={stats.lastUpdated}
        />
      </div>
    </div>
  );
};

export default AdminDashboard;
