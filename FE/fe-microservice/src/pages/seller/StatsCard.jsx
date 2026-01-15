import React from 'react';
import '../../styles/admin/main.css';

const StatsCard = ({ title, value, lastUpdated }) => {
  return (
    <div className="stats-card">
      <h3 className="stats-title">{title}</h3>
      <p className="stats-value">{value}</p>
      {lastUpdated && (
        <p className="stats-updated">
          Cập nhật: {new Date(lastUpdated).toLocaleString()}
        </p>
      )}
    </div>
  );
};

export default StatsCard;
