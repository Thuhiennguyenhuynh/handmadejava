import React from "react";
import { Card, Row, Col, Form, Input, Button } from "antd";
import chungAnh from "../assets/images/15.jpg";

export default function Contact() {
  return (
    <div
      style={{
        padding: 20,
        maxWidth: 900,
        margin: "0 auto",
        color: "#5a3d2b",
      }}
    >
      {/* ẢNH 2 ĐỨA */}
      <div style={{ textAlign: "center", marginBottom: 30 }}>
        <img
          src={chungAnh}
          alt="LyLy & Thu Hiền"
          style={{
            width: "100%",
            maxWidth: "420px",
            height: "auto",
            borderRadius: "20px",
            objectFit: "cover",
            boxShadow: "0 4px 15px rgba(0,0,0,0.2)",
          }}
        />
      </div>

      {/* TIÊU ĐỀ */}
      <h2
        style={{
          textAlign: "center",
          marginBottom: 20,
          fontSize: "28px",
          fontWeight: "bold",
          color: "#8B4513",
        }}
      >
        💗 Liên hệ Handmade Shop
      </h2>

      {/* THÔNG TIN LIÊN HỆ */}
      <Row gutter={[20, 20]}>
        {/* Thu Hiền */}
        <Col xs={24} md={12}>
          <Card
            title="Thu Hiền"
            bordered={false}
            style={{
              borderRadius: 12,
              background: "#f8f1e7",
              boxShadow: "0 3px 10px rgba(0,0,0,0.15)",
            }}
          >
            <p>📞 0123 456 789</p>
            <p>📧 thuhien@example.com</p>
            <p>📍 Hồ Chí Minh</p>
          </Card>
        </Col>

        {/* Ly Ly */}
        <Col xs={24} md={12}>
          <Card
            title="Ly Ly"
            bordered={false}
            style={{
              borderRadius: 12,
              background: "#f8f1e7",
              boxShadow: "0 3px 10px rgba(0,0,0,0.15)",
            }}
          >
            <p>📞 0987 654 321</p>
            <p>📧 lyly@example.com</p>
            <p>📍 Hồ Chí Minh</p>
          </Card>
        </Col>
      </Row>

      {/* FORM GÓP Ý */}
      <h3
        style={{
          marginTop: 40,
          fontSize: "22px",
          fontWeight: "bold",
          color: "#8B4513",
        }}
      >
        💌 Gửi góp ý / đặt hàng nhanh
      </h3>

      <Card
        style={{
          marginTop: 15,
          borderRadius: 12,
          background: "#fff7f0",
          boxShadow: "0 3px 10px rgba(0,0,0,0.12)",
        }}
      >
        <Form layout="vertical">
          <Form.Item name="name" label="Tên của bạn">
            <Input placeholder="Nhập tên..." />
          </Form.Item>

          <Form.Item name="email" label="Email">
            <Input placeholder="Email của bạn..." />
          </Form.Item>

          <Form.Item name="content" label="Nội dung góp ý / yêu cầu">
            <Input.TextArea rows={4} placeholder="Nhập nội dung..." />
          </Form.Item>

          <Button type="primary" style={{ background: "#8B4513" }} block>
Gửi ngay
          </Button>
        </Form>
      </Card>

      <p style={{ textAlign: "center", marginTop: 30, color: "#8B4513" }}>
        💕 Cảm ơn bạn đã ghé thăm Handmade Shop!  
        <br />Chúng mình luôn sẵn sàng tư vấn & hỗ trợ mua hàng.
      </p>
    </div>
  );
}