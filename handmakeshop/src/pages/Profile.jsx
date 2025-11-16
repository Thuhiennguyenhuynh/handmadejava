import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { message, Card, Typography, Spin, Avatar, Row, Col } from "antd";
import axios from "axios";
import { UserOutlined } from "@ant-design/icons";

const { Title, Text } = Typography;

export default function Profile() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    const token = localStorage.getItem("userToken");
    if (!token) {
      message.warning("Bạn cần đăng nhập!");
      navigate("/user/login");
      return;
    }

    axios.get("http://localhost:8081/api/auth/me", {
      headers: { Authorization: `Bearer ${token}` }
    })
    .then(res => setUser(res.data))
    .catch(err => {
      console.error("Không lấy được thông tin user:", err);
      message.error("Token không hợp lệ hoặc hết hạn, vui lòng đăng nhập lại");
      localStorage.removeItem("userToken");
      navigate("/user/login");
    })
    .finally(() => setLoading(false));
  }, []);

  if (loading) {
    return (
      <div style={{ textAlign: "center", marginTop: 100 }}>
        <Spin size="large" />
      </div>
    );
  }

  if (!user) return null;

  return (
    <Row justify="center" style={{ marginTop: 50 }}>
      <Col xs={24} sm={18} md={12} lg={10}>
        <Card
          title={<Title level={3}>Thông tin cá nhân</Title>}
          bordered={false}
          style={{ borderRadius: 10, boxShadow: "0 4px 12px rgba(0,0,0,0.1)" }}
        >
          <div style={{ textAlign: "center", marginBottom: 20 }}>
            <Avatar size={100} icon={<UserOutlined />} />
          </div>

          <Row gutter={[16, 12]}>
            <Col span={12}><Text strong>Username:</Text></Col>
            <Col span={12}><Text>{user.username}</Text></Col>

            <Col span={12}><Text strong>Tên:</Text></Col>
            <Col span={12}><Text>{user.name}</Text></Col>

            <Col span={12}><Text strong>Email:</Text></Col>
            <Col span={12}><Text>{user.email}</Text></Col>

            <Col span={12}><Text strong>Phone:</Text></Col>
            <Col span={12}><Text>{user.phone}</Text></Col>

            <Col span={12}><Text strong>Địa chỉ:</Text></Col>
            <Col span={12}><Text>{user.address}</Text></Col>
          </Row>
        </Card>
      </Col>
    </Row>
  );
}
