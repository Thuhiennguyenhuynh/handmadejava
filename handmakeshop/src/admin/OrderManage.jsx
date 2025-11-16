import React, { useEffect, useState } from "react";
import axios from "axios";
import { getAdminToken } from "../services/AdminServices";
import { Table, Button, Modal, Form } from "react-bootstrap";

export default function OrderManage() {
  const [orders, setOrders] = useState([]);
  const [selectedOrder, setSelectedOrder] = useState(null);
  const [showModal, setShowModal] = useState(false);

  const token = getAdminToken();

  // ✅ Lấy tất cả đơn hàng (endpoint giả định: /api/order/all)
  const fetchOrders = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/order/all", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setOrders(res.data);
    } catch (err) {
      console.error(err);
      alert("Không lấy được danh sách đơn hàng!");
    }
  };

  useEffect(() => {
    fetchOrders();
  }, []);

  // ✅ Hiển thị chi tiết đơn hàng
  const handleViewOrder = (order) => {
    setSelectedOrder(order);
    setShowModal(true);
  };

  const handleCloseModal = () => {
    setSelectedOrder(null);
    setShowModal(false);
  };

  // ✅ Cập nhật trạng thái đơn hàng
  const handleUpdateStatus = async (orderId, newStatus) => {
    if (!window.confirm(`Xác nhận đổi trạng thái đơn hàng #${orderId} thành ${newStatus}?`)) return;

    try {
      await axios.put(
        `http://localhost:8081/api/order/${orderId}/status?status=${newStatus}`,
        {},
        {
          headers: { Authorization: `Bearer ${token}` },
        }
      );
      alert("Cập nhật trạng thái thành công!");
      fetchOrders();
    } catch (err) {
      console.error(err);
      alert("Cập nhật trạng thái thất bại!");
    }
  };

  return (
    <div className="container mt-4">
      <h2>📦 Quản lý đơn hàng</h2>

      <Table striped bordered hover>
        <thead>
          <tr>
            <th>STT</th>
            <th>Order ID</th>
            <th>User ID</th>
            <th>Tổng tiền</th>
            <th>Trạng thái</th>
            <th>Ngày tạo</th>
            <th>Ngày cập nhật</th>
            <th>Hành động</th>
          </tr>
        </thead>
        <tbody>
          {orders.length === 0 ? (
            <tr>
              <td colSpan="8" className="text-center">
                Không có đơn hàng nào.
              </td>
            </tr>
          ) : (
            orders.map((order, idx) => (
              <tr key={order.id}>
                <td>{idx + 1}</td>
                <td>{order.id}</td>
                <td>{order.userId}</td>
                <td>{order.totalPrice.toLocaleString()} ₫</td>
                <td>{order.status}</td>
                <td>{order.createdAt}</td>
                <td>{order.updatedAt}</td>
                <td>
                  <Button
                    size="sm"
                    variant="info"
                    className="me-2"
                    onClick={() => handleViewOrder(order)}
                  >
                    Xem
                  </Button>
                  <Button
                    size="sm"
                    variant="success"
                    className="me-2"
                    onClick={() => handleUpdateStatus(order.id, "COMPLETED")}
                  >
                    Hoàn thành
                  </Button>
                  <Button
                    size="sm"
                    variant="danger"
                    onClick={() => handleUpdateStatus(order.id, "CANCELLED")}
                  >
                    Hủy
                  </Button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </Table>

      {/* 🪟 Modal chi tiết đơn hàng */}
      <Modal show={showModal} onHide={handleCloseModal} size="lg">
        <Modal.Header closeButton>
          <Modal.Title>Chi tiết đơn hàng #{selectedOrder?.id}</Modal.Title>
        </Modal.Header>
        <Modal.Body>
          {selectedOrder && selectedOrder.items?.length > 0 ? (
            <Table striped bordered>
              <thead>
                <tr>
                  <th>STT</th>
                  <th>ID Sản phẩm</th>
                  <th>Tên sản phẩm</th>
                  <th>Giá</th>
                  <th>Số lượng</th>
                  <th>Tổng</th>
                </tr>
              </thead>
              <tbody>
                {selectedOrder.items.map((item, idx) => (
                  <tr key={item.id}>
                    <td>{idx + 1}</td>
                    <td>{item.productId}</td>
                    <td>{item.productName}</td>
                    <td>{item.price.toLocaleString()} ₫</td>
                    <td>{item.quantity}</td>
                    <td>{(item.price * item.quantity).toLocaleString()} ₫</td>
                  </tr>
                ))}
              </tbody>
            </Table>
          ) : (
            <p>Đơn hàng không có sản phẩm.</p>
          )}
        </Modal.Body>
        <Modal.Footer>
          <Button variant="secondary" onClick={handleCloseModal}>
            Đóng
          </Button>
        </Modal.Footer>
      </Modal>
    </div>
  );
}
