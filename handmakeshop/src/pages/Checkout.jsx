import React, { useEffect, useState } from "react";
import { useSearchParams, useNavigate } from "react-router-dom";
import { Card, Input, Button, InputNumber, message } from "antd";
import { getProductById } from "../services/ApiServices";

export default function Checkout() {
  const [params] = useSearchParams();
  const productId = params.get("productId");

  const navigate = useNavigate();
  const [product, setProduct] = useState(null);
  const [qty, setQty] = useState(1);

  const [receiver, setReceiver] = useState({
    name: "",
    phone: "",
    address: "",
  });

  useEffect(() => {
    const fetch = async () => {
      try {
        const p = await getProductById(productId);
        setProduct(p);
      } catch (e) {
        console.error(e);
        message.error("Không tải được sản phẩm");
      }
    };
    if (productId) fetch();
  }, [productId]);

  const handleOrder = () => {
    if (!receiver.name || !receiver.phone || !receiver.address) {
      message.error("Vui lòng nhập đầy đủ thông tin nhận hàng!");
      return;
    }

    message.success("Đặt hàng thành công 🎉 Chúng tôi sẽ liên hệ sớm!");
    navigate("/"); // quay về trang chủ
  };

  if (!product)
    return <div style={{ padding: 40, textAlign: "center" }}>Đang tải…</div>;

  const total = product.price * qty;

  return (
    <div
      style={{
        maxWidth: 900,
        margin: "0 auto",
        padding: "20px",
      }}
    >
      <h1 style={{ marginBottom: 20 }}>Thanh toán</h1>

      {/* Sản phẩm */}
      <Card
        style={{
          padding: 20,
          borderRadius: 12,
          boxShadow: "0 3px 12px rgba(0,0,0,0.15)",
          marginBottom: 30,
        }}
      >
        <div style={{ display: "flex", gap: 20 }}>
          <img
            src={product.imageUrl}
            alt={product.name}
            style={{
              width: 250,
              height: 250,
              objectFit: "cover",
              borderRadius: 10,
            }}
          />
          <div style={{ flex: 1 }}>
            <h2>{product.name}</h2>
            <h3 style={{ color: "#b15c30" }}>
              Giá: {product.price.toLocaleString()} đ
            </h3>

            {/* Số lượng */}
            <div style={{ marginTop: 10 }}>
              <p>Số lượng:</p>
              <InputNumber
                min={1}
                value={qty}
                onChange={(v) => setQty(v)}
              />
            </div>

            <h3 style={{ marginTop: 20, fontWeight: "bold", color: "#c44" }}>
              Tổng tiền: {total.toLocaleString()} đ
            </h3>
          </div>
        </div>
      </Card>

      {/* Form người nhận */}
      <Card
        title="Thông tin người nhận"
        style={{
          borderRadius: 12,
          boxShadow: "0 3px 12px rgba(0,0,0,0.1)",
        }}
      >
        <Input
          placeholder="Họ tên"
          style={{ marginBottom: 10 }}
          value={receiver.name}
          onChange={(e) => setReceiver({ ...receiver, name: e.target.value })}
        />

        <Input
          placeholder="Số điện thoại"
          style={{ marginBottom: 10 }}
          value={receiver.phone}
          onChange={(e) => setReceiver({ ...receiver, phone: e.target.value })}
        />

        <Input
          placeholder="Địa chỉ"
          style={{ marginBottom: 20 }}
          value={receiver.address}
          onChange={(e) => setReceiver({ ...receiver, address: e.target.value })}
        />

        <Button
          type="primary"
          size="large"
          block
          onClick={handleOrder}
          style={{
            background: "#b15c30",
            borderColor: "#b15c30",
            height: 45,
            fontSize: 17,
          }}
        >
          Xác nhận đặt hàng
        </Button>
      </Card>
    </div>
  );
}
