import React, { useEffect, useState } from "react";
import { Table, Button, Modal, Form, Input, Select, message, Popconfirm } from "antd";
import axios from "axios";

const { Option } = Select;

export default function UserManage() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(false);
  const [modalOpen, setModalOpen] = useState(false);
  const [editingUser, setEditingUser] = useState(null);

  const [form] = Form.useForm(); // instance form
  const token = localStorage.getItem("adminToken");

  const fetchUsers = async () => {
    setLoading(true);
    try {
      const res = await axios.get("http://localhost:8081/api/auth/users", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setUsers(res.data);
      message.success("Danh sách người dùng đã được tải thành công!");
     
    } catch (err) {
      console.error(err);
      message.error("Không thể tải danh sách người dùng");
      window.alert("Không thể tải danh sách người dùng");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  const handleDelete = async (id, username) => {
    setLoading(true);
    try {
      await axios.delete(`http://localhost:8081/api/auth/users/${id}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      message.success("Xóa người dùng thành công");
      window.alert(`Xóa người dùng ${username} thành công`);
      fetchUsers();
    } catch (err) {
      console.error(err);
      message.error("Xóa thất bại");
      window.alert("Xóa người dùng thất bại");
    } finally {
      setLoading(false);
    }
  };

  const handleEdit = (user) => {
    setEditingUser(user);
    setModalOpen(true);
    form.setFieldsValue({
      username: user.username,
      name: user.name,
      email: user.email,
      phone: user.phone,
      address: user.address,
      role: user.role,
      password: "",
    });
    message.info(`Đang chỉnh sửa người dùng: ${user.username}`);
   
  };

  const handleAdd = () => {
    setEditingUser(null);
    setModalOpen(true);
    form.resetFields();
    message.info("Thêm người dùng mới");
    
  };

  const handleSubmit = async (values) => {
    setLoading(true);
    try {
      if (editingUser) {
        await axios.put(`http://localhost:8081/api/auth/users/${editingUser.id}`, values, {
          headers: { Authorization: `Bearer ${token}` },
        });
        message.success("Cập nhật người dùng thành công");
        window.alert(`Cập nhật người dùng ${editingUser.username} thành công`);
      } else {
        await axios.post("http://localhost:8081/api/auth/register", values, {
          headers: { Authorization: `Bearer ${token}` },
        });
        message.success("Thêm người dùng thành công");
        window.alert(`Thêm người dùng ${values.username} thành công`);
      }
      setModalOpen(false);
      setEditingUser(null);
      fetchUsers();
    } catch (err) {
      console.error(err);
      message.error("Thao tác thất bại");
      window.alert("Thao tác thất bại. Kiểm tra console để biết chi tiết");
    } finally {
      setLoading(false);
    }
  };

  const columns = [
    { title: "ID", dataIndex: "id" },
    { title: "Username", dataIndex: "username" },
    { title: "Full Name", dataIndex: "name" },
    { title: "Email", dataIndex: "email" },
    { title: "Phone", dataIndex: "phone" },
    { title: "Address", dataIndex: "address" },
    { title: "Role", dataIndex: "role" },
    {
      title: "Hành động",
      render: (_, record) => (
        <>
          <Button type="link" onClick={() => handleEdit(record)}>Edit</Button>
          <Popconfirm
            title={`Bạn có chắc muốn xóa người dùng ${record.username}?`}
            onConfirm={() => handleDelete(record.id, record.username)}
            okText="Có"
            cancelText="Không"
          >
            <Button type="link" danger>Delete</Button>
          </Popconfirm>
        </>
      ),
    },
  ];

  return (
    <div>
      <h2>Quản lý người dùng</h2>
      <Button type="primary" style={{ marginBottom: 16 }} onClick={handleAdd}>
        Thêm người dùng
      </Button>
      <Table
        rowKey="id"
        dataSource={users}
        columns={columns}
        loading={loading}
        scroll={{ x: "max-content" }}
      />

      <Modal
        title={editingUser ? "Sửa người dùng" : "Thêm người dùng"}
        open={modalOpen}
        onCancel={() => setModalOpen(false)}
        footer={null}
      >
        <Form
          form={form}
          onFinish={handleSubmit}
          layout="vertical"
        >
          <Form.Item label="Username" name="username" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item label="Full Name" name="name">
            <Input />
          </Form.Item>
          <Form.Item label="Email" name="email">
            <Input />
          </Form.Item>
          <Form.Item label="Phone" name="phone">
            <Input />
          </Form.Item>
          <Form.Item label="Address" name="address">
            <Input />
          </Form.Item>
          <Form.Item label="Role" name="role" rules={[{ required: true }]}>
            <Select>
              <Option value="USER">USER</Option>
              <Option value="ADMIN">ADMIN</Option>
            </Select>
          </Form.Item>
          <Form.Item label="Password" name="password">
            <Input.Password placeholder={editingUser ? "Để trống nếu không đổi" : "Nhập mật khẩu"} />
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" block>
              {editingUser ? "Lưu" : "Thêm"}
            </Button>
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
