import React, { useEffect, useState } from "react";
import axios from "axios";
import { Table, Button, Modal } from "antd";

const CartManage = () => {
  const [carts, setCarts] = useState([]);
  const [products, setProducts] = useState([]);
  const [users, setUsers] = useState([]);
  const [selectedCart, setSelectedCart] = useState(null);
  const [loading, setLoading] = useState(false);
  const [open, setOpen] = useState(false);

  // Token admin (nếu có)
  const adminToken = localStorage.getItem("adminToken"); 

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    setLoading(true);
    try {
      // Lấy tất cả carts
      const cartsResp = await axios.get("http://localhost:8081/api/cart/all", {
        headers: { Authorization: `Bearer ${adminToken}` }
      });
      setCarts(cartsResp.data);

      // Lấy tất cả products
      const productsResp = await axios.get("http://localhost:8081/api/products");
      setProducts(productsResp.data);

      // Lấy tất cả users (nếu backend có API /users)
      const usersResp = await axios.get("http://localhost:8081/api/users");
      setUsers(usersResp.data);
    } catch (error) {
      console.error("Lỗi khi tải dữ liệu:", error);
    } finally {
      setLoading(false);
    }
  };

  // Map productId -> product info
  const productsMap = {};
  products.forEach((p) => (productsMap[p.id] = p));

  // Map userId -> user info
  const usersMap = {};
  users.forEach((u) => (usersMap[u.id] = u));

  const showDetails = (cart) => {
    setSelectedCart(cart);
    setOpen(true);
  };

  const handleDelete = async (cart) => {
    if (window.confirm("Xác nhận xóa giỏ hàng này?")) {
      try {
        await axios.delete(`http://localhost:8081/api/cart/${cart.userId}/clear`, {
          headers: { Authorization: `Bearer ${adminToken}` },
        });
        fetchData();
      } catch (error) {
        console.error("Không thể xóa giỏ hàng:", error);
      }
    }
  };

  const columns = [
    {
      title: "ID",
      dataIndex: "id",
      key: "id",
      width: 80,
    },
    {
      title: "Người dùng",
      dataIndex: "userId",
      key: "userName",
      render: (userId) => usersMap[userId]?.name || `#${userId}`,
    },
    {
      title: "Tổng sản phẩm",
      render: (_, record) => record.items?.length || 0,
    },
    {
      title: "Tổng tiền",
      render: (_, record) =>
        record.items
          ? record.items
              .reduce((sum, i) => sum + (productsMap[i.productId]?.price || 0) * i.quantity, 0)
              .toLocaleString() + " đ"
          : "0 đ",
    },
    {
      title: "Thao tác",
      key: "action",
      render: (_, record) => (
        <div style={{ display: "flex", gap: "8px" }}>
          <Button type="primary" onClick={() => showDetails(record)}>
            Xem chi tiết
          </Button>
          <Button danger onClick={() => handleDelete(record)}>
            Xóa
          </Button>
        </div>
      ),
    },
  ];

  return (
    <div style={{ padding: "20px" }}>
      <h2 style={{ marginBottom: "15px" }}>🛒 Quản lý giỏ hàng</h2>

      <Table
        columns={columns}
        dataSource={carts}
        loading={loading}
        rowKey="id"
        bordered
        pagination={{ pageSize: 6 }}
      />

      <Modal
        open={open}
        title={`Chi tiết giỏ hàng #${selectedCart?.id}`}
        footer={<Button onClick={() => setOpen(false)}>Đóng</Button>}
        onCancel={() => setOpen(false)}
        width={700}
      >
        {selectedCart && (
          <div>
            <p>
              <b>Người dùng:</b> {usersMap[selectedCart.userId]?.name || `#${selectedCart.userId}`}
            </p>
            <table style={{ width: "100%", borderCollapse: "collapse" }}>
              <thead>
                <tr>
                  <th style={th}>Tên sản phẩm</th>
                  <th style={th}>Số lượng</th>
                  <th style={th}>Giá</th>
                  <th style={th}>Thành tiền</th>
                </tr>
              </thead>
              <tbody>
                {selectedCart.items?.map((item) => {
                  const product = productsMap[item.productId];
                  const price = product?.price || 0;
                  return (
                    <tr key={item.id}>
                      <td style={td}>{item.productName}</td>
                      <td style={td}>{item.quantity}</td>
                      <td style={td}>{price.toLocaleString()} đ</td>
                      <td style={td}>{(price * item.quantity).toLocaleString()} đ</td>
                    </tr>
                  );
                })}
              </tbody>
            </table>

            <p style={{ marginTop: "15px", textAlign: "right" }}>
              <b>Tổng tiền: </b>
              {selectedCart.items
                ?.reduce(
                  (sum, i) => sum + (productsMap[i.productId]?.price || 0) * i.quantity,
                  0
                )
                .toLocaleString()}{" "}
              đ
            </p>
          </div>
        )}
      </Modal>
    </div>
  );
};

const th = { borderBottom: "1px solid #ddd", textAlign: "left", padding: "6px" };
const td = { borderBottom: "1px solid #f0f0f0", padding: "6px" };

export default CartManage;
