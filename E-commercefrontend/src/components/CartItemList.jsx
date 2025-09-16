import React, { useState, useEffect } from "react";
import axios from "axios";
import CartItem from "./CartItem";
import "./CartItemList.css";
import { useNavigate } from "react-router-dom";

function CartItemList() {
  const [cartItems, setCartItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handlePlaceOrder = async () => {
  try {
    const token = localStorage.getItem("token");
    const res = await axios.post(
      "http://localhost:8080/api/order/place",
      {},
      { headers: { Authorization: `Bearer ${token}` } }
    );
    console.log("Order placed:", res.data);
    navigate("/orders");
  } catch (err) {
    setError(err.response?.data || err.message);
  }
};



  useEffect(() => {
    const token = localStorage.getItem("token");

    axios
      .get("http://localhost:8080/api/cart", {
        headers: { Authorization: `Bearer ${token}` },
      })
      .then((response) => {
        setCartItems(response.data.items || []);
      })
      .catch((err) => {
        console.error("Error fetching cart items:", err);
        setError("Failed to load cart items.");
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <p className="loading">Loading cart items...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="cart-container">
    <div className="cartItem-list">
      {cartItems.map((cartItem) => (
        <CartItem key={cartItem.id} cartItem={cartItem} />
      ))}
    </div>

  <div className="cart-summary">
  <h2>Order Summary</h2>
  <p>Total Items: {cartItems.length}</p>
  <button onClick={handlePlaceOrder} className="placeorder-btn">
    Place Your Order
  </button>
  </div>


    </div>
  );
}

export default CartItemList;
