import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Form, Input, Button, Card, message, Modal } from "antd";
import { loginApi } from "../../services/ApiServices";

export default function Login() {
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleGoRegister = () => {
    navigate("/register");
  };

  const onFinish = async (values) => {
    setLoading(true);
    try {
      const tokenOrObj = await loginApi(values.username, values.password);

      let token = null;
      let username = null;
      let role = null;

      if (!tokenOrObj) throw new Error("Empty response from server");

      if (typeof tokenOrObj === "string") {
        token = tokenOrObj;
        username = values.username;
      } else if (typeof tokenOrObj === "object") {
        token = tokenOrObj.token ?? tokenOrObj;
        username = tokenOrObj.username ?? values.username;
        role = tokenOrObj.role ?? null;
      }

      if (!token) throw new Error("No token returned");

      // Lưu token và username
      localStorage.setItem("userToken", token);
      localStorage.setItem("username", username);
      if (role) localStorage.setItem("userRole", role);

      message.success("Đăng nhập thành công!");
      navigate("/");
      window.location.reload();

    } catch (err) {
      console.error(err);
      const text = err.response?.data || err.message;

      // 🔥 Nếu backend trả: "User not found"
      if (typeof text === "string" && text.includes("not found")) {
        Modal.confirm({
          title: "Tài khoản không tồn tại",
          content: "Bạn có muốn đăng ký tài khoản mới không?",
          okText: "Đăng ký ngay",
          cancelText: "Hủy",
          onOk: handleGoRegister,
        });
        return;
      }

      message.error(typeof text === "string" ? text : "Đăng nhập thất bại");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: 420, margin: "40px auto" }}>
      <Card title="Đăng nhập">
        <Form name="login" layout="vertical" onFinish={onFinish}>
          <Form.Item
            name="username"
            label="Tên đăng nhập"
            rules={[{ required: true, message: "Nhập tên đăng nhập" }]}
          >
            <Input placeholder="username" />
          </Form.Item>

          <Form.Item
            name="password"
            label="Mật khẩu"
            rules={[{ required: true, message: "Nhập mật khẩu" }]}
          >
            <Input.Password placeholder="password" />
          </Form.Item>

          <Form.Item>
            <Button type="primary" htmlType="submit" loading={loading} block>
              Đăng nhập
            </Button>
          </Form.Item>

          {/* Nút chuyển sang đăng ký */}
          <Button
            type="link"
            block
            onClick={() => navigate("/register")}
          >
            Chưa có tài khoản? Đăng ký ngay
          </Button>
        </Form>
      </Card>
    </div>
  );
}
