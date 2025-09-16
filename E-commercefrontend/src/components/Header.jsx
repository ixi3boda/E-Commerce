import React from "react";
import "./Header.css";
import { useNavigate } from "react-router-dom";

function Header(){

  const navigate = useNavigate();

  const handleProfileClick = () => {
    navigate("/profile");
  };

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

     return (
    <div className="headbar">
      <div className="headbar-left">
        <h2 className="headbar-title">Admin Dashboard</h2>
      </div>

      <div className="headbar-right">
        <button  onClick={handleProfileClick} className="headbar-btn">Profile</button>
        <button onClick={handleLogout} className="headbar-btn logout">Logout</button>
      </div>
    </div>
  );
}
export default Header;