import React, {useEffect, useState } from "react";
import Product from "./Product";
import "./ProductsList.css";
import axios from "axios";

function ProductsList({ searchTerm }){
   const [products,setProducts] = useState([]);
   const [loading,setLoading] = useState(true);
   const [error,setError] = useState("");

   useEffect(() => {
  const fetchProducts = async () => {
    setLoading(true); 
    try {
      let url = "http://localhost:8080/api/products";
      if (searchTerm && searchTerm.trim() !== "") {
        url += `/search?name=${encodeURIComponent(searchTerm)}`;
      }
      const res = await axios.get(url);
      setProducts(res.data);
      setError("");
    } catch (err) {
      console.error("Error fetching products:", err);
      setError("Failed to fetch products");
    } finally {
      setLoading(false);
    }
  };

  fetchProducts();
}, [searchTerm]);


  if (loading) return <p className="loading">Loading products...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="products-list">
      {products.map((product) => (
        <Product key={product.id} product={product} />
      ))}
    </div>
  );
  
}
export default ProductsList;