import React, { useEffect, useState } from "react";
import axios from "axios";
import { getAdminToken } from "../services/AdminServices";
import { Modal, Button, Form, Table, Image } from "react-bootstrap";

export default function PostManage() {
  const [posts, setPosts] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editPost, setEditPost] = useState(null);

  const token = getAdminToken();

  // Lấy danh sách bài viết
  const fetchPosts = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/posts", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setPosts(res.data);
    } catch (err) {
      console.error(err);
      alert("Không lấy được danh sách bài viết!");
    }
  };

  useEffect(() => {
    fetchPosts();
  }, []);

  const handleShowModal = (post = null) => {
    setEditPost(post);
    setShowModal(true);
  };

  const handleCloseModal = () => {
    setEditPost(null);
    setShowModal(false);
  };

  // Thêm / sửa post
  const handleSubmit = async (e) => {
    e.preventDefault();
    const form = e.target;

    const formData = new FormData();
    formData.append(
      "post",
      new Blob(
        [
          JSON.stringify({
            title: form.title.value,
            content: form.content.value,
          }),
        ],
        { type: "application/json" }
      )
    );

    if (form.imageFile.files[0]) {
      formData.append("image", form.imageFile.files[0]);
    }

    try {
      if (editPost) {
        await axios.put(
          `http://localhost:8081/api/posts/${editPost.id}`,
          formData,
          {
            headers: {
              Authorization: `Bearer ${token}`,
              "Content-Type": "multipart/form-data",
            },
          }
        );
        alert("Cập nhật bài viết thành công!");
      } else {
        await axios.post("http://localhost:8081/api/posts", formData, {
          headers: {
            Authorization: `Bearer ${token}`,
            "Content-Type": "multipart/form-data",
          },
        });
        alert("Thêm bài viết thành công!");
      }

      handleCloseModal();
      fetchPosts();
    } catch (err) {
      console.error(err);
      alert("Lỗi khi lưu bài viết!");
    }
  };

  // Xóa bài viết
  const handleDelete = async (id) => {
    if (!window.confirm("Bạn chắn chắn muốn xóa?")) return;
    try {
      await axios.delete(`http://localhost:8081/api/posts/${id}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchPosts();
    } catch (err) {
      console.error(err);
      alert("Xóa bài viết thất bại!");
    }
  };

  return (
    <div className="container mt-4">
      <h2>Quản lý bài viết</h2>

      <button className="btn btn-success mb-3" onClick={() => handleShowModal()}>
        Thêm bài viết
      </button>

      <Table striped bordered hover>
        <thead>
          <tr>
            <th>STT</th>
            <th>ID</th>
            <th>Ảnh</th>
            <th>Tiêu đề</th>
            <th>Nội dung</th>
            <th>Ngày tạo</th>
            <th>Hành động</th>
          </tr>
        </thead>

        <tbody>
          {posts.map((p, idx) => (
            <tr key={p.id}>
              <td>{idx + 1}</td>
              <td>{p.id}</td>
              <td>
                {p.imageUrl ? (
                  <Image src={p.imageUrl} thumbnail width={80} />
                ) : (
                  "Không có"
                )}
              </td>
              <td>{p.title}</td>
              <td className="text-truncate" style={{ maxWidth: 200 }}>
                {p.content}
              </td>
              <td>{p.createdAt}</td>
              <td>
                <button
                  className="btn btn-warning btn-sm me-2"
                  onClick={() => handleShowModal(p)}
                >
                  Sửa
                </button>
                <button
                  className="btn btn-danger btn-sm"
                  onClick={() => handleDelete(p.id)}
                >
                  Xóa
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>

      {/* Modal thêm / sửa bài viết */}
      <Modal show={showModal} onHide={handleCloseModal}>
        <Form onSubmit={handleSubmit}>
          <Modal.Header closeButton>
            <Modal.Title>{editPost ? "Sửa bài viết" : "Thêm bài viết"}</Modal.Title>
          </Modal.Header>
          <Modal.Body>
            <Form.Group className="mb-3">
              <Form.Label>Tiêu đề</Form.Label>
              <Form.Control
                type="text"
                name="title"
                defaultValue={editPost?.title || ""}
                required
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Nội dung</Form.Label>
              <Form.Control
                as="textarea"
                rows={5}
                name="content"
                defaultValue={editPost?.content || ""}
                required
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Ảnh</Form.Label>
              <Form.Control type="file" name="imageFile" accept="image/*" />
              {editPost?.imageUrl && (
                <div className="mt-2">
                  <Image src={editPost.imageUrl} thumbnail width={100} />
                </div>
              )}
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
