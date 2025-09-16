import React from "react";
import Header from "../components/Header";
import Sidebar from "../components/Sidebar";
import "./AdminDashboard.css";

function AdminDashboard() {
  return (
    <div className="admindashboard-container">
      <div className="admindashboard-header">
        <Header />
      </div>

      <div className="admindashboard-content">
        <div className="admindashboard-sidebar">
          <Sidebar />
        </div>

        <div className="admindashboard-main">
          <h2>Welcome to Admin Dashboard</h2>
          <p>This is the main content area.</p>
        </div>
      </div>
    </div>
  );
}

export default AdminDashboard;
