// src/admin/CategoryManage.jsx
import React, { useEffect, useState } from "react";
import axios from "axios";
import { getAdminToken } from "../services/AdminServices";
import { Modal, Button, Form, Table } from "react-bootstrap";

export default function CategoryManage() {
  const [categories, setCategories] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editCategory, setEditCategory] = useState(null);
  const [searchInput, setSearchInput] = useState(""); // input tạm thời
  const [keyword, setKeyword] = useState(""); // keyword để lọc

  const token = getAdminToken();

  // Lấy danh sách danh mục
  const fetchCategories = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/categories", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setCategories(res.data);
    } catch (err) {
      console.error(err);
      alert("Không lấy được danh mục!");
    }
  };

  useEffect(() => {
    fetchCategories();
  }, []);

  const handleShowModal = (category = null) => {
    setEditCategory(category);
    setShowModal(true);
  };

  const handleCloseModal = () => {
    setEditCategory(null);
    setShowModal(false);
  };

  // Thêm/Sửa danh mục
  const handleSubmit = async (e) => {
    e.preventDefault();
    const form = e.target;
    const data = {
      name: form.name.value,
      description: form.description.value,
    };

    try {
      if (editCategory) {
        await axios.put(`http://localhost:8081/api/categories/${editCategory.id}`, data, {
          headers: { Authorization: `Bearer ${token}` },
        });
        alert("Cập nhật danh mục thành công!");
      } else {
        await axios.post("http://localhost:8081/api/categories", data, {
          headers: { Authorization: `Bearer ${token}` },
        });
        alert("Thêm danh mục thành công!");
      }
      handleCloseModal();
      fetchCategories();
    } catch (err) {
      console.error(err);
      alert("Lưu danh mục thất bại!");
    }
  };

  // Xóa danh mục
  const handleDelete = async (id) => {
    if (!window.confirm("Bạn có chắc muốn xóa danh mục này?")) return;
    try {
      await axios.delete(`http://localhost:8081/api/categories/${id}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchCategories();
    } catch (err) {
      console.error(err);
      alert("Xóa thất bại!");
    }
  };

  // Khi nhấn nút tìm
  const handleSearch = () => {
    setKeyword(searchInput); // cập nhật keyword để lọc danh sách
  };

  // Lọc danh mục theo keyword (Tên hoặc Mô tả)
  const filteredCategories = categories.filter(
    (c) =>
      c.name.toLowerCase().includes(keyword.toLowerCase()) ||
      c.description?.toLowerCase().includes(keyword.toLowerCase())
  );

  return (
    <div className="container mt-4">
      <h2>Quản lý danh mục</h2>

      <div className="d-flex justify-content-between mb-3">
        <div className="input-group w-50">
          <input
            type="text"
            className="form-control"
            placeholder="Tìm danh mục..."
            value={searchInput}
            onChange={(e) => setSearchInput(e.target.value)}
          />
          <button className="btn btn-primary" onClick={handleSearch}>
            Tìm
          </button>
        </div>
        <button className="btn btn-success" onClick={() => handleShowModal()}>
          Thêm danh mục
        </button>
      </div>

      <Table striped bordered hover>
        <thead>
          <tr>
            <th>STT</th>
            <th>ID</th>
            <th>Tên danh mục</th>
            <th>Mô tả</th>
            <th>Hành động</th>
          </tr>
        </thead>
        <tbody>
          {filteredCategories.map((c, idx) => (
            <tr key={c.id}>
              <td>{idx + 1}</td>
              <td>{c.id}</td>
              <td>{c.name}</td>
              <td>{c.description}</td>
              <td>
                <button
                  className="btn btn-warning btn-sm me-2"
                  onClick={() => handleShowModal(c)}
                >
                  Sửa
                </button>
                <button
                  className="btn btn-danger btn-sm"
                  onClick={() => handleDelete(c.id)}
                >
                  Xóa
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>

      {/* Modal Thêm/Sửa */}
      <Modal show={showModal} onHide={handleCloseModal}>
        <Form onSubmit={handleSubmit}>
          <Modal.Header closeButton>
            <Modal.Title>{editCategory ? "Sửa danh mục" : "Thêm danh mục"}</Modal.Title>
          </Modal.Header>
          <Modal.Body>
            <Form.Group>
              <Form.Label>Tên danh mục</Form.Label>
              <Form.Control
                type="text"
                name="name"
                defaultValue={editCategory?.name || ""}
                required
              />
            </Form.Group>
            <Form.Group className="mt-3">
              <Form.Label>Mô tả</Form.Label>
              <Form.Control
                type="text"
                name="description"
                defaultValue={editCategory?.description || ""}
              />
            </Form.Group>
          </Modal.Body>
          <Modal.Footer>
            <Button variant="secondary" onClick={handleCloseModal}>
              Hủy
            </Button>
            <Button type="submit" variant="primary">
              Lưu
            </Button>
          </Modal.Footer>
        </Form>
      </Modal>
    </div>
  );
}
