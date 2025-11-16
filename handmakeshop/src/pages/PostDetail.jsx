import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import { Card, Spin, Button, message } from "antd";
import { getPostById } from "../services/ApiServices";

const PLACEHOLDER = "https://via.placeholder.com/600x400?text=No+Image";

export default function PostDetail() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [post, setPost] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPost = async () => {
      setLoading(true);
      try {
        const res = await getPostById(id);
        if (!res) throw new Error("Bài viết không tồn tại");
        setPost(res);
      } catch (err) {
        console.error(err);
        message.error(err.message || "Lỗi tải bài viết");
        navigate("/posts"); // quay về trang danh sách nếu lỗi
      } finally {
        setLoading(false);
      }
    };
    fetchPost();
  }, [id, navigate]);

  if (loading)
    return (
      <div style={{ padding: 60, textAlign: "center" }}>
        <Spin size="large" />
      </div>
    );

  return (
    <div style={{ maxWidth: 800, margin: "40px auto" }}>
      <Button onClick={() => navigate("/posts")} style={{ marginBottom: 20 }}>
        Quay lại
      </Button>
      <Card
        title={post.title}
        cover={
          <img
            src={post.imageUrl || PLACEHOLDER}
            alt={post.title}
            style={{ width: "100%", height: 400, objectFit: "cover" }}
            onError={(e) => (e.currentTarget.src = PLACEHOLDER)}
          />
        }
      >
        <p><strong>Ngày đăng:</strong> {new Date(post.createdAt).toLocaleDateString()}</p>
        <p>{post.content}</p>
      </Card>
    </div>
  );
}
