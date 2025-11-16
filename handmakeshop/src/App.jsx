// import { useState } from 'react'
// import reactLogo from './assets/react.svg'
// import viteLogo from '/vite.svg'
// import './App.css'

// function App() {
//   const [count, setCount] = useState(0)

//   return (
//     <>
//       <div>
//         <a href="https://vite.dev" target="_blank">
//           <img src={viteLogo} className="logo" alt="Vite logo" />
//         </a>
//         <a href="https://react.dev" target="_blank">
//           <img src={reactLogo} className="logo react" alt="React logo" />
//         </a>
//       </div>
//       <h1>Vite + React</h1>
//       <div className="card">
//         <button onClick={() => setCount((count) => count + 1)}>
//           count is {count}
//         </button>
//         <p>
//           Edit <code>src/App.jsx</code> and save to test HMR
//         </p>
//       </div>
//       <p className="read-the-docs">
//         Click on the Vite and React logos to learn more
//       </p>
//     </>
//   )
// }

// export default App
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
import ProductList from "./pages/ProductList";
import ProductDetail from "./pages/ProductDetail";
import Category from "./pages/Category";
import CategoriesList from "./pages/CategoryList";
import Post from "./pages/Post";
import PostDetail from "./pages/PostDetail"
import About from "./pages/About";
import Contact from "./pages/Contact";
import Cart from "./pages/Cart";
import Checkout from "./pages/Checkout";
import Login from "./pages/User/Login";
import Register from "./pages/User/Register";
import Profile  from "./pages/Profile";


import AdminLayout from "./admin/AdminLayout";
import Dashboard from "./admin/Dashboard";
import BannerManage from "./admin/BannerManage";
import ProductManage from "./admin/ProductManage";
import CategoryManage from "./admin/CategoryManage";
import PostManage from "./admin/PostManage";
import CartManage from "./admin/CartManage";
import OrderManage from "./admin/OrderManage";
import UserManage from "./admin/UserManage";
import AdminLogin from "./admin/AdminLogin";

import UserLayout from "./layouts/UserLayout"; // 👈 thêm dòng này

function App() {
  return (
    <Router>
      <Routes>
        {/* --- User layout routes --- */}
        <Route element={<UserLayout />}>
          <Route path="/" element={<Home />} />
          <Route path="/products" element={<ProductList />} />
          <Route path="/products/:id" element={<ProductDetail />} />
          <Route path="/categories/:id" element={<Category />} />
              <Route path="/categorieslist" element={<CategoriesList />} />
          
          <Route path="/posts" element={<Post />} />
          <Route path="/posts/:id" element={<PostDetail />} />
          <Route path="/about" element={<About />} />
          <Route path="/contact" element={<Contact />} />
           <Route path="/cart" element={<Cart />} />
           <Route path="/checkout" element={<Checkout />} />
          <Route path="/user/profile" element={<Profile />} />
        </Route>

        {/* --- User Auth (Không nằm trong UserLayout) --- */}
        <Route path="/user/login" element={<Login />} />
        <Route path="/user/register" element={<Register />} />

        {/* --- Admin public --- */}
        <Route path="/admin/login" element={<AdminLogin />} />

        {/* --- Admin protected --- */}
        <Route path="/admin/*" element={<AdminLayout />}>
          <Route index element={<Dashboard />} />
          <Route path="dashboard" element={<Dashboard />} />
          <Route path="banners" element={<BannerManage />} />
          <Route path="products" element={<ProductManage />} />
          <Route path="categories" element={<CategoryManage />} />
          <Route path="posts" element={<PostManage />} />
          <Route path="carts" element={<CartManage />} />
          <Route path="orders" element={<OrderManage />} />
          <Route path="users" element={<UserManage />} />
        </Route>
      </Routes>
    </Router>
  );
}

export default App;
