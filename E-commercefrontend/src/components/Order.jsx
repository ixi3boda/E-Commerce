import React, { useState } from "react";
import CartItem from "./CartItem";
import axios from "axios";
import "./Order.css";

function Order({ order }) {
  const [status, setStatus] = useState(order.status);
  const [error, setError] = useState("");

  const handleUpdateStatus = async (e) => {
  e.preventDefault();
  try {
    const token = localStorage.getItem("token");
    await axios.post(
      `http://localhost:8080/api/order/update?status=${status}`,
      order,
      { headers: { Authorization: `Bearer ${token}` } }
    );
    alert("Order status updated successfully!");
  } catch (err) {
    console.error(err);
    setError("Failed to update status");
  }
};


  return (
    <div className="order-container">
      <div className="order-user-name">
        <p>Username: {order.userDTO.username}</p>
      </div>

      <div className="order-items">
      {order.items.map((item) => (
       <li key={item.id}>
       {item.productDTO.name} - {item.quantity} pcs @ ${item.priceAtPurchase}
       </li>
      ))}
      </div>

      <div className="order-status">
        <p>Order status: {status}</p>
      </div>

      <div className="order-updatestatus">
        <form onSubmit={handleUpdateStatus}>
          <label>
            <input
              type="radio"
              name="status"
              checked={status === "PENDING"}
              onChange={() => setStatus("PENDING")}
            />{" "}
            Pending
          </label>
          <label>
            <input
              type="radio"
              name="status"
              checked={status === "SHIPPED"}
              onChange={() => setStatus("SHIPPED")}
            />{" "}
            Shipped
          </label>
          <label>
            <input
              type="radio"
              name="status"
              checked={status === "DELIVERED"}
              onChange={() => setStatus("DELIVERED")}
            />{" "}
            Delivered
          </label>
          <label>
            <input
              type="radio"
              name="status"
              checked={status === "CANCELLED"}
              onChange={() => setStatus("CANCELLED")}
            />{" "}
            Cancelled
          </label>

          <button type="submit" className="order-updatestatus-button">
            Update Status
          </button>
        </form>
      </div>

      {error && <p className="error">{error}</p>}
    </div>
  );
}

export default Order;
