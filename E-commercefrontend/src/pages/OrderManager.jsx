import React, { useState, useEffect } from "react";
import "./OrderManager.css";
import axios from "axios";
import Order from "../components/Order";

function OrderManager() {
  const [orders, setOrders] = useState([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

   const fetchOrders = () => {
    const token = localStorage.getItem("token");
    axios
      .get("http://localhost:8080/api/order/all", {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      })
      .then((response) => {
        setOrders(response.data);
      })
      .catch((err) => {
        console.error("Error fetching orders:", err);
        setError("Failed to load orders.");
      })
      .finally(() => {
        setLoading(false);
      });
  };

  useEffect(() => {
    fetchOrders();
  }, []);

  if (loading) return <p className="orders-loading">Loading orders...</p>;
  if (error) return <p className="orders-error">{error}</p>;

  return (
    <div className="orders-container">
      <h2 className="orders-header">Manage Orders</h2>
      {orders.length === 0 ? (
        <p>No orders found.</p>
      ) : (
        orders.map((order) => (
          <Order key={order.id} order={order} />
        ))
      )}
    </div>
  );
}

export default OrderManager;
