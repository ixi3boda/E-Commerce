import React, { useState, useEffect } from "react";
import axios from "axios";
import "./EditProduct.css";

function EditProduct({ id }) {
  const [formData, setFormData] = useState({
    name: "",
    description: "",
    price: "",
    stockQuantity: "",
    discount: "",
    deliveryDays: "",
    productPic: "",
  });

  useEffect(() => {
    axios
      .get(`http://localhost:8080/api/products/${id}`)
      .then((res) => {
        setFormData(res.data);
      })
      .catch((err) => {
        console.error("Error fetching product:", err);
      });
  }, [id]);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleEdit = (e) => {
    e.preventDefault();
    axios
      .put(`http://localhost:8080/api/products/${id}`, formData, {
        headers: {
          Authorization: `Bearer ${localStorage.getItem("token")}`,
        },
      })
      .then((res) => {
        alert("Product updated successfully!");
        console.log("Updated Product:", res.data);
      })
      .catch((err) => {
        console.error("Error updating product:", err);
        alert("Failed to update product.");
      });
  };

  return (
    <div className="editproduct-container">
      <form className="editproduct-form" onSubmit={handleEdit}>
        <label>Name:</label>
        <input
          type="text"
          name="name"
          value={formData.name}
          onChange={handleChange}
        />
        <br />

        <label>Description:</label>
        <input
          type="text"
          name="description"
          value={formData.description}
          onChange={handleChange}
        />
        <br />

        <label>Price:</label>
        <input
          type="number"
          name="price"
          value={formData.price}
          onChange={handleChange}
        />
        <br />

        <label>Stock Quantity:</label>
        <input
          type="number"
          name="stockQuantity"
          value={formData.stockQuantity}
          onChange={handleChange}
        />
        <br />

        <label>Discount:</label>
        <input
          type="number"
          name="discount"
          value={formData.discount}
          onChange={handleChange}
        />
        <br />

        <label>Delivery Days:</label>
        <input
          type="number"
          name="deliveryDays"
          value={formData.deliveryDays}
          onChange={handleChange}
        />
        <br />

        <label>Product Picture URL:</label>
        <input
          type="text"
          name="productPic"
          value={formData.productPic}
          onChange={handleChange}
        />
        <br />

        <button type="submit">Update Product</button>
      </form>
    </div>
  );
}

export default EditProduct;
