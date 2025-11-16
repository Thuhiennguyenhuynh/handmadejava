import React, { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap/dist/js/bootstrap.bundle.min.js";

function Header() {
  const navigate = useNavigate();
  const token = localStorage.getItem("userToken");
  const username = localStorage.getItem("username");

  const [cartCount, setCartCount] = useState(0);
  const [keyword, setKeyword] = useState("");

  // Cập nhật cart count
  useEffect(() => {
    const updateCartCount = () => {
      const cart = JSON.parse(localStorage.getItem("cart")) || [];
      const total = cart.reduce((sum, item) => sum + item.quantity, 0);
      setCartCount(total);
    };
    updateCartCount();

    // Lắng nghe localStorage thay đổi
    window.addEventListener("storage", updateCartCount);
    return () => window.removeEventListener("storage", updateCartCount);
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("userToken");
    localStorage.removeItem("username");
    localStorage.removeItem("userRole");
    navigate("/");
    window.location.reload();
  };

  const handleSearch = (e) => {
    e.preventDefault();
    if (keyword.trim()) {
      navigate(`/products/search?keyword=${encodeURIComponent(keyword)}`);
      setKeyword("");
    }
  };

  return (
    <nav className="navbar navbar-expand-lg" style={{ backgroundColor: "#8B4513" }}>
      <div className="container">
        {/* Logo */}
        <Link className="navbar-brand text-white fw-bold" to="/">
          Handmade Shop
        </Link>

        {/* Toggle */}
        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#nav"
          aria-controls="nav"
          aria-expanded="false"
          aria-label="Toggle navigation"
        >
          <span className="navbar-toggler-icon" style={{ filter: "invert(1)" }}></span>
        </button>

        <div className="collapse navbar-collapse" id="nav">
          {/* Left nav */}
          <ul className="navbar-nav me-auto align-items-center">
            <li className="nav-item">
              <Link className="nav-link text-white" to="/">Trang chủ</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/products">Sản phẩm</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/categorieslist">Danh mục</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/about">Giới thiệu</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/posts">Bài viết</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/contact">Liên hệ</Link>
            </li>
          </ul>

          {/* Search */}
          <form className="d-flex me-3" onSubmit={handleSearch}>
            <input
              className="form-control me-2"
              type="search"
              placeholder="Tìm sản phẩm..."
              value={keyword}
              onChange={(e) => setKeyword(e.target.value)}
            />
            <button className="btn btn-light" type="submit">Tìm</button>
          </form>

          {/* Right nav */}
          <ul className="navbar-nav align-items-center">
            {/* Cart */}
            <li className="nav-item position-relative mx-2">
              <Link className="nav-link text-white" to="/cart" style={{ fontSize: "22px" }}>
                🛒
              </Link>
              {cartCount > 0 && (
                <span
                  className="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger"
                  style={{ fontSize: "11px", pointerEvents: "none" }}
                >
                  {cartCount}
                </span>
              )}
            </li>

            {/* User */}
            {token ? (
              <li className="nav-item dropdown">
                <button
                  className="nav-link dropdown-toggle text-white btn btn-link"
                  id="userDropdown"
                  data-bs-toggle="dropdown"
                  aria-expanded="false"
                >
                  Xin chào, {username}
                </button>
                <ul className="dropdown-menu dropdown-menu-end" aria-labelledby="userDropdown">
                  <li>
                    <Link className="dropdown-item" to="/user/profile">Profile</Link>
                  </li>
                  <li>
                    <button className="dropdown-item" onClick={handleLogout}>Đăng xuất</button>
                  </li>
                </ul>
              </li>
            ) : (
              <li className="nav-item">
                <Link className="nav-link text-white" to="/user/login">Đăng nhập</Link>
              </li>
            )}
          </ul>
        </div>
      </div>
    </nav>
  );
}

export default Header;
