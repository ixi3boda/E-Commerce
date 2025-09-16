import axios from "axios";
import React, { useState, useEffect } from "react";
import "./ProductManager.css";
import EditProduct from "./EditProduct";

function ProductManager() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [editingProduct, setEditingProduct] = useState(null);
  const [showAddForm, setShowAddForm] = useState(false);

  const [newProduct, setNewProduct] = useState({
    name: "",
    description: "",
    price: "",
    stockQuantity: "",
    discount: "",
    deliveryDays: "",
    productPic: "",
  });

  const handleDeleteProduct = async (product) => {
    try {
      const token = localStorage.getItem("token");
      await axios.delete(`http://localhost:8080/api/products/${product.id}`, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });

      alert("Product deleted successfully!");
      setProducts(products.filter((p) => p.id !== product.id));
    } catch (error) {
      console.error("Error deleting product:", error);
      alert("Failed to delete product. Please try again.");
    }
  };

  const handleEditProduct = (product) => {
    setEditingProduct(product);
  };

  const handleNewChange = (e) => {
    const { name, value } = e.target;
    setNewProduct((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleAddProduct = async (e) => {
    e.preventDefault();
    try {
      const token = localStorage.getItem("token");
      const response = await axios.post(
        "http://localhost:8080/api/products",
        newProduct,
        {
          headers: {
            Authorization: `Bearer ${token}`,
            "Content-Type": "application/json",
          },
        }
      );

      alert("Product added successfully!");
      setProducts([...products, response.data]);
      setShowAddForm(false);
      setNewProduct({
        name: "",
        description: "",
        price: "",
        stockQuantity: "",
        discount: "",
        deliveryDays: "",
        productPic: "",
      });
    } catch (error) {
      console.error("Error adding product:", error);
      alert("Failed to add product. Please try again.");
    }
  };

  useEffect(() => {
    axios
      .get("http://localhost:8080/api/products")
      .then((response) => {
        setProducts(response.data);
      })
      .catch((err) => {
        console.error("Error fetching products:", err);
        setError("Failed to load products.");
      })
      .finally(() => {
        setLoading(false);
      });
  }, []);

  if (loading) return <p className="loading">Loading products...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="productmanager-container">
      <h2>Product Manager</h2>

      <button
        className="addproduct-toggle-btn"
        onClick={() => setShowAddForm(!showAddForm)}
      >
        {showAddForm ? "Cancel" : "Add New Product"}
      </button>

      {showAddForm && (
        <form className="addproduct-form" onSubmit={handleAddProduct}>
          <input
            type="text"
            name="name"
            placeholder="Product Name"
            value={newProduct.name}
            onChange={handleNewChange}
            required
          />
          <input
            type="text"
            name="description"
            placeholder="Description"
            value={newProduct.description}
            onChange={handleNewChange}
            required
          />
          <input
            type="number"
            name="price"
            placeholder="Price"
            value={newProduct.price}
            onChange={handleNewChange}
            required
          />
          <input
            type="number"
            name="stockQuantity"
            placeholder="Stock Quantity"
            value={newProduct.stockQuantity}
            onChange={handleNewChange}
            required
          />
          <input
            type="number"
            step="0.01"
            name="discount"
            placeholder="Discount (0.1 = 10%)"
            value={newProduct.discount}
            onChange={handleNewChange}
            required
          />
          <input
            type="number"
            name="deliveryDays"
            placeholder="Delivery Days"
            value={newProduct.deliveryDays}
            onChange={handleNewChange}
            required
          />
          <input
            type="text"
            name="productPic"
            placeholder="Image URL"
            value={newProduct.productPic}
            onChange={handleNewChange}
            required
          />

          <button type="submit" className="addproduct-submit-btn">
            Add Product
          </button>
        </form>
      )}

      {products.map((product) => (
        <div className="product-container" key={product.id}>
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

          <div className="product-delete">
            <button
              className="product-delete-btn"
              onClick={() => handleDeleteProduct(product)}
            >
              Delete product
            </button>
          </div>

          <div className="product-edit">
            <button
              className="product-update-btn"
              onClick={() => handleEditProduct(product)}
            >
              Update product
            </button>
          </div>
        </div>
      ))}

      {editingProduct && <EditProduct id={editingProduct.id} />}
    </div>
  );
}

export default ProductManager;
