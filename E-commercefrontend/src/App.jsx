import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";  
import Login from "./pages/Login";
import Register from "./pages/Register";
import Home from "./pages/Home";
import Product from "./components/Product";
import ProductManager from "./pages/ProductManager";
import AdminDashboard from "./pages/AdminDashboard";
import OrderManager from "./pages/OrderManager";
import UserManager from "./pages/UserManager";
import Profile from "./pages/Profile";
import CartItemList from "./components/CartItemList";
import Orders from "./pages/Orders";
import UpdateProfile from './pages/UpdateProfile';
import './App.css'

function App() {
  return (
    <Routes>
     <Route path="/" element={<Login />} />
     <Route path = "/Register" element={<Register />}/>
     <Route path = "/Home" element = {<Home />} />
     <Route path="/product/:id" element={<Product />} />
     <Route path="/admin/products" element ={<ProductManager />} />
     <Route path="/admin/dashboard" element={<AdminDashboard />} />
     <Route path="/admin/orders" element={<OrderManager />} />
     <Route path="/admin/users" element={<UserManager />} />
     <Route path="/profile" element={<Profile />} />
     <Route path="/cart" element={<CartItemList  />} />
     <Route path="/orders" element={<Orders  />} />
     <Route path="/profile/update" element={<UpdateProfile  />} />
    </Routes>
  )
}

export default App
