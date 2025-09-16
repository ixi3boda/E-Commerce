import React, { useState } from "react";
import "./Home.css";
import { useNavigate } from "react-router-dom";
import { FaUser, FaBox, FaShoppingCart, FaSearch, FaSignOutAlt } from "react-icons/fa";
import ProductsList from "../components/ProductsList";

function Home() {
  const navigate = useNavigate();
  const [searchTerm, setSearchTerm] = useState("");

  const handleSearch = (e) => {
    e.preventDefault();
  };

  const handleProfile = () => navigate("/profile");
  const handleOrders = () => navigate("/orders");
  const handleCart = () => navigate("/cart");
  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <div className="home-container">
      <div className="header-container">
        <div className="header-title">
          <p onClick={() => navigate("/")}>E-commerce</p>
        </div>

        <form className="home-search" onSubmit={handleSearch}>
          <input
            type="text"
            placeholder="Search products..."
            className="home-search-input"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
          <button type="submit" className="home-search-btn">
            <FaSearch />
          </button>
        </form>

        <div className="header-nav">
          <div onClick={handleProfile} className="header-nav-item">
            <FaUser /> Profile
          </div>
          <div onClick={handleOrders} className="header-nav-item">
            <FaBox /> Orders
          </div>
          <div onClick={handleCart} className="header-nav-item">
            <FaShoppingCart /> Cart
          </div>
          <div onClick={handleLogout} className="header-nav-item logout-btn">
            <FaSignOutAlt /> Logout
          </div>
        </div>
      </div>

      <div className="products-container">
        <ProductsList searchTerm={searchTerm} />
      </div>
    </div>
  );
}

export default Home;
