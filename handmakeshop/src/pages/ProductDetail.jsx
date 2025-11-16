// src/pages/ProductDetail.jsx
import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { getProductById, getRelatedProducts } from "../services/ApiServices";
import { Card, Row, Col, Spin, Button, InputNumber, message } from "antd";
import 'bootstrap/dist/css/bootstrap.min.css';

const PLACEHOLDER = "https://via.placeholder.com/600x400?text=No+Image";

export default function ProductDetail() {
  const { id } = useParams();
  const [product, setProduct] = useState(null);
  const [related, setRelated] = useState([]);
  const [loading, setLoading] = useState(true);
  const [addingCart, setAddingCart] = useState(false);
  const [quantity, setQuantity] = useState(1);

  // Lấy thông tin user từ localStorage
  const userId = localStorage.getItem("userId"); 
  const token = localStorage.getItem("userToken");

  // Lấy chi tiết sản phẩm và sản phẩm liên quan
  useEffect(() => {
    const fetchData = async () => {
      setLoading(true);
      try {
        const p = await getProductById(id);
        setProduct(p);
        const rel = await getRelatedProducts(id);
        setRelated(rel || []);
      } catch(err) {
        console.error(err);
        message.error("Không tải được sản phẩm");
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, [id]);

  // Thêm vào giỏ hàng
  const handleAddToCart = async () => {
    if (!userId) {
      message.warning("Bạn cần đăng nhập để thêm vào giỏ hàng");
      return;
    }
    if (!product) {
      message.error("Sản phẩm không hợp lệ");
      return;
    }
    if (quantity < 1 || quantity > product.quantity) {
      message.warning(`Số lượng phải từ 1 đến ${product.quantity}`);
      return;
    }

    console.log("DEBUG: Thêm vào giỏ", { userId, productId: product.id, quantity });

    setAddingCart(true);
    try {
      const res = await fetch(
        `http://localhost:8081/api/cart/${userId}/add?productId=${product.id}&quantity=${quantity}`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
            Authorization: token ? `Bearer ${token}` : "",
          },
        }
      );

      if (!res.ok) {
        const errText = await res.text();
        throw new Error(errText || "Thêm vào giỏ hàng thất bại");
      }

      const updatedCart = await res.json();
      console.log("DEBUG: Cart updated:", updatedCart);
      message.success("✅ Đã thêm vào giỏ hàng!");
      setQuantity(1); // reset số lượng sau khi thêm
    } catch(err) {
      console.error("ERROR addToCart:", err);
      message.error("❌ Thêm vào giỏ hàng thất bại: " + err.message);
    } finally {
      setAddingCart(false);
    }
  };

  if (loading) return <div className="text-center p-5"><Spin size="large"/></div>;
  if (!product) return <div className="p-4">Không tìm thấy sản phẩm</div>;

  return (
    <div className="container my-4">
      {/* Sản phẩm chính */}
      <Row className="mb-4">
        <Col xs={12} md={6}>
          <img 
            src={product.imageUrl || PLACEHOLDER} 
            alt={product.name} 
            className="img-fluid rounded shadow-sm"
            onError={e => e.currentTarget.src = PLACEHOLDER}
          />
        </Col>
        <Col xs={12} md={6}>
          <h2 className="text-brown fw-bold">{product.name}</h2>
          <p className="fst-italic text-muted">{product.description}</p>
          <div className="my-3">
            <h4 className="text-danger">{Number(product.finalPrice ?? product.price).toLocaleString()} đ</h4>
            {product.discount > 0 && (
              <div className="text-decoration-line-through text-secondary">
                {Number(product.price).toLocaleString()} đ
              </div>
            )}
          </div>
          <p>Số lượng hiện có: {product.quantity}</p>
          <p>Danh mục: {product.categoryName}</p>

          {/* Chọn số lượng và thêm vào giỏ hàng */}
          <div className="d-flex align-items-center my-3">
            <InputNumber 
              min={1} 
              max={product.quantity} 
              value={quantity} 
              onChange={val => setQuantity(val)} 
            />
            <Button 
              type="primary" 
              className="ms-2"
              loading={addingCart}
              onClick={handleAddToCart}
            >
              Thêm vào giỏ hàng
            </Button>
          </div>
        </Col>
      </Row>

      {/* Sản phẩm liên quan */}
      <div className="my-5">
        <h3 className="fw-bold text-brown mb-3">Sản phẩm liên quan</h3>
        <Row className="g-3">
          {related.map(r => (
            <Col key={r.id} xs={12} sm={6} md={4} lg={3}>
              <Card
                hoverable
                cover={
                  <img 
                    src={r.imageUrl || PLACEHOLDER} 
                    alt={r.name} 
                    className="img-fluid" 
                    style={{height:180, objectFit:'cover'}}
                    onError={e=>e.currentTarget.src=PLACEHOLDER}
                  />
                }
              >
                <Card.Meta 
                  title={<Link to={`/products/${r.id}`}>{r.name}</Link>} 
                  description={<div className="fw-bold text-danger">{Number(r.finalPrice ?? r.price).toLocaleString()} đ</div>} 
                />
              </Card>
            </Col>
          ))}
        </Row>
      </div>
    </div>
  );
}
