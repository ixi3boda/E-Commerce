import React from "react";
import axios from "axios";
import "./Product.css";

function Product({ product }) {
  const handleAddToCart = async () => {
  try {
    const token = localStorage.getItem("token");
    console.log("JWT token:", token);
    if (!token) {
      console.warn("No token found — user might not be logged in");
      alert("Please login first");
      return;
    }

    const payload = {
      quantity: 1,
      productDTO: { id: product.id }
    };
    console.log("POST payload:", payload);

    const response = await axios.post(
      "http://localhost:8080/api/cart/add",
      payload,
      {
        headers: {
          Authorization: `Bearer ${token}`,
          "Content-Type": "application/json",
        },
      }
    );

    console.log("Added to cart:", response.data);
  } catch (err) {
    console.error("Add to cart failed - full error:", err);
    if (err.response) {
      console.error("status:", err.response.status);
      console.error("response data:", err.response.data);
      if (err.response.status === 403) {
        alert("Forbidden (403): check backend CSRF or role/authority requirements. See console for details.");
      } else if (err.response.status === 401) {
        alert("Unauthorized (401): token missing/invalid/expired.");
      }
    } else {
      console.error("Network / CORS / other error:", err.message);
    }
  }
};


  return (
    <div className="product-container">
      <div className="product-name">
        <p>{product.name}</p>
      </div>

      <div className="product-pic">
        <img src={product.productPic} alt={product.name} />
      </div>

      <div className="product-price-before">
        <p>${product.price}</p>
      </div>

      <div className="product-discount">
        <p>Discount: {product.discount * 100}%</p>
      </div>

      <div className="product-price-after">
        <p>
          ${(product.price - product.price * product.discount).toFixed(2)}
        </p>
      </div>

      <div className="product-deliveryDays">
        <p>Delivery in {product.deliveryDays} days</p>
      </div>

      <div className="product-stock">
        <p>Only {product.stockQuantity} left in stock</p>
      </div>

      <div className="product-actions">
        {product.stockQuantity > 0 ? (
          <button className="add-to-cart" onClick={handleAddToCart}>
            Add to Cart
          </button>
        ) : (
          <button className="out-of-stock" disabled>
            Out of Stock
          </button>
        )}
      </div>
    </div>
  );
}

export default Product;
