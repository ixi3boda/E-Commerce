import React, { useState, useEffect } from "react";
import axios from "axios";
import "./Orders.css";

function Orders() {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchOrders = () => {
    const token = localStorage.getItem("token");
    axios
      .get("http://localhost:8080/api/order", {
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

  const cancelOrder = async (orderId) => {
    try {
      const token = localStorage.getItem("token");
      await axios.delete("http://localhost:8080/api/order/cancel", {
        headers: { Authorization: `Bearer ${token}` },
        data: { id: orderId },
      });
      alert(`Order #${orderId} cancelled successfully`);
      fetchOrders(); 
    } catch (err) {
      console.error("Error cancelling order:", err);
      alert("Failed to cancel order.");
    }
  };

  if (loading) return <p>Loading orders...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
  <div className="orders-container">
    {orders.length === 0 ? (
      <p>No orders found.</p>
    ) : (
      orders.map((order) => (
        <div className="order-container" key={order.id}>
          <h3>Order #{order.id}</h3>
          <p className="order-status">Status: {order.status}</p>

          <div className="order-items">
            {order.items.map((item) => (
              <div key={item.id} className="order-item">
                <img
                  src={item.productDTO.productPic}
                  alt={item.productDTO.name}
                  className="order-img"
                />
                <div>
                  <h4>{item.productDTO.name}</h4>
                  <p>Quantity: {item.quantity}</p>
                  <p>Price at purchase: ${item.priceAtPurchase}</p>
                </div>
              </div>
            ))}
          </div>

{order.status === "PENDING" && (
  <div className="order-actions">
    <button
      className="cancel-btn"
      onClick={() => cancelOrder(order.id)}
    >
      Cancel Order
    </button>
  </div>
)}
        </div>
      ))
    )}
  </div>
);


}

export default Orders;
