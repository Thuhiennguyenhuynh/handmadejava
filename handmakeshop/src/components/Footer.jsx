// src/components/Footer.jsx
import React from "react";
import 'bootstrap/dist/css/bootstrap.min.css';

const Footer = () => {
  return (
    <footer className="bg-dark text-light pt-4">
      <div className="container">
        <div className="row">
          {/* About */}
          <div className="col-md-4 mb-3">
            <h5>Handmade Shop</h5>
            <p>Chúng tôi tạo ra những sản phẩm handmade độc đáo, chất lượng và đầy tâm huyết.</p>
          </div>

          {/* Quick Links */}
          <div className="col-md-4 mb-3">
            <h5>Liên kết nhanh</h5>
            <ul className="list-unstyled">
              <li><a href="/" className="text-light text-decoration-none">Trang chủ</a></li>
              <li><a href="/products" className="text-light text-decoration-none">Sản phẩm</a></li>
              <li><a href="/about" className="text-light text-decoration-none">Giới thiệu</a></li>
              <li><a href="/contact" className="text-light text-decoration-none">Liên hệ</a></li>
            </ul>
          </div>

          {/* Contact */}
          <div className="col-md-4 mb-3">
            <h5>Liên hệ</h5>
            <p>Email: info@handmade.com</p>
            <p>Điện thoại: 0123 456 789</p>
            <div>
              <a href="#" className="text-light me-2"><i className="fab fa-facebook-f"></i></a>
              <a href="#" className="text-light me-2"><i className="fab fa-instagram"></i></a>
              <a href="#" className="text-light"><i className="fab fa-twitter"></i></a>
            </div>
          </div>
        </div>

        <div className="text-center mt-3 border-top pt-3">
          &copy; {new Date().getFullYear()} Handmade Shop. All rights reserved.
        </div>
      </div>
    </footer>
  );
};

export default Footer;
