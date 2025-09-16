import React from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "./CartItem.css";

function CartItem({ cartItem }) {
  const { id, quantity, productDTO } = cartItem;
  const navigate = useNavigate();

  const handleRemoveFromCart = async () => {
  try {
    const token = localStorage.getItem("token");

    await axios.delete(`http://localhost:8080/api/cart/remove/${productDTO.id}`, {
      headers: { Authorization: `Bearer ${token}` }
    });

    alert(`${productDTO.name} removed from cart!`);
    window.location.reload();
  } catch (error) {
    console.error("Error removing item:", error);
    alert("Failed to remove item from cart.");
  }
};

  return (
    <div className="cart-item">
      <img src={productDTO.productPic} alt={productDTO.name} />

      <div className="cart-item-details">
        <h3>{productDTO.name}</h3>
        <p>{productDTO.description}</p>
        <p>Price: ${productDTO.price}</p>
        <p>Quantity: {quantity}</p>
      </div>

      <div className="cart-item-actions">
        <button onClick={() => navigate(`/product/${productDTO.id}`)}>
          View Item
        </button>
        <button onClick={handleRemoveFromCart} className="remove-btn">
          Remove
        </button>
      </div>
    </div>
  );
}

export default CartItem;
