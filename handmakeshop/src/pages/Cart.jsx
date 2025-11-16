import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Cart() {
  const [cart, setCart] = useState([]);

  useEffect(() => {
    const saved = JSON.parse(localStorage.getItem("cart")) || [];
    setCart(saved);
  }, []);

  const updateQuantity = (id, amount) => {
    const newCart = cart
      .map((item) =>
        item.id === id
          ? { ...item, quantity: Math.max(1, item.quantity + amount) }
          : item
      );
    setCart(newCart);
    localStorage.setItem("cart", JSON.stringify(newCart));
  };

  const removeItem = (id) => {
    const newCart = cart.filter((item) => item.id !== id);
    setCart(newCart);
    localStorage.setItem("cart", JSON.stringify(newCart));
  };

  const totalPrice = cart.reduce(
    (sum, item) => sum + item.price * item.quantity,
    0
  );

  if (cart.length === 0) {
    return (
      <div className="container text-center py-5">
        <h2 className="fw-bold">Giỏ hàng trống</h2>
        <p className="text-muted">Hãy thêm vài món handmade dễ thương vào nha ✨</p>
        <Link to="/products" className="btn btn-warning mt-3">
          Mua sắm ngay
        </Link>
      </div>
    );
  }

  return (
    <div className="container py-5">
      <h2 className="fw-bold mb-4">Giỏ hàng của bạn</h2>

      <div className="row">
        <div className="col-lg-8">
          {cart.map((item) => (
            <div
              key={item.id}
              className="card mb-3 p-3 shadow-sm"
              style={{ borderRadius: "12px" }}
            >
              <div className="row g-3 align-items-center">
                <div className="col-md-2">
                  <img
                    src={item.imageUrl || "https://via.placeholder.com/120"}
                    alt={item.name}
                    className="img-fluid rounded"
                  />
                </div>

                <div className="col-md-4">
                  <h5 className="fw-bold">{item.name}</h5>
                  <p className="text-muted mb-1">
                    {item.price.toLocaleString()} đ
                  </p>
                </div>

                {/* Quantity buttons */}
                <div className="col-md-3 d-flex align-items-center">
                  <button
                    className="btn btn-outline-secondary"
                    onClick={() => updateQuantity(item.id, -1)}
                  >
                    -
                  </button>
                  <span className="mx-3 fs-5">{item.quantity}</span>
                  <button
                    className="btn btn-outline-secondary"
                    onClick={() => updateQuantity(item.id, 1)}
                  >
                    +
                  </button>
                </div>

                {/* Remove item */}
                <div className="col-md-3 text-end">
                  <button
                    className="btn btn-danger"
gửi em ảnh vs
onClick={() => removeItem(item.id)}
                  >
                    Xóa
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>

        {/* Order Summary */}
        <div className="col-lg-4">
          <div className="card p-4 shadow-sm" style={{ borderRadius: "12px" }}>
            <h4 className="fw-bold mb-3">Tạm tính</h4>

            <div className="d-flex justify-content-between mb-2">
              <span>Tổng cộng:</span>
              <span className="fw-bold">
                {totalPrice.toLocaleString()} đ
              </span>
            </div>

            <button className="btn btn-warning w-100 mt-3 fw-bold">
              Tiến hành thanh toán
            </button>

            <Link
              to="/products"
              className="btn btn-outline-secondary w-100 mt-2"
            >
              Tiếp tục mua sắm
            </Link>
          </div>
        </div>
      </div>
    </div>
  );
}