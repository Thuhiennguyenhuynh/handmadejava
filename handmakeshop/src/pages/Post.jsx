import React, { useEffect, useState } from "react";
import { Row, Col, Card, Select, Spin, Empty, Input } from "antd";
import { useNavigate } from "react-router-dom";
import { getAllPosts } from "../services/ApiServices";

const { Meta } = Card;
const { Option } = Select;
const PLACEHOLDER = "https://via.placeholder.com/400x300?text=No+Image";

export default function Post() {
  const [posts, setPosts] = useState([]);
  const [filteredPosts, setFilteredPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [sortOrder, setSortOrder] = useState("newest"); // newest or oldest
  const [search, setSearch] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const fetchPosts = async () => {
      setLoading(true);
      try {
        const allPosts = await getAllPosts();
        setPosts(allPosts);
        setFilteredPosts(allPosts);
      } catch (err) {
        console.error("Lỗi tải bài viết:", err);
      } finally {
        setLoading(false);
      }
    };
    fetchPosts();
  }, []);

  // Bộ lọc + sắp xếp
  useEffect(() => {
    let filtered = [...posts];

    // lọc theo search title
    if (search) {
      filtered = filtered.filter((p) =>
        p.title.toLowerCase().includes(search.toLowerCase())
      );
    }

    // sắp xếp theo ngày
    filtered.sort((a, b) => {
      const dateA = new Date(a.createdAt);
      const dateB = new Date(b.createdAt);
      return sortOrder === "newest" ? dateB - dateA : dateA - dateB;
    });

    setFilteredPosts(filtered);
  }, [posts, search, sortOrder]);

  if (loading)
    return (
      <div style={{ padding: 60, textAlign: "center" }}>
        <Spin size="large" />
      </div>
    );

  return (
    <div style={{ padding: 20 }}>
      <h2>Tất cả bài viết</h2>

      {/* Bộ lọc và sắp xếp */}
      <div style={{ marginBottom: 20, display: "flex", gap: 10 }}>
        <Input
          placeholder="Tìm kiếm theo tiêu đề..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
          style={{ width: 200 }}
        />
        <Select
          value={sortOrder}
          onChange={(value) => setSortOrder(value)}
          style={{ width: 160 }}
        >
          <Option value="newest">Mới nhất</Option>
          <Option value="oldest">Cũ nhất</Option>
        </Select>
        <button
          onClick={() => {
            setSearch("");
            setSortOrder("newest");
          }}
        >
          Hủy bộ lọc
        </button>
      </div>

      {filteredPosts.length === 0 ? (
        <Empty description="Không có bài viết" />
      ) : (
        <Row gutter={[16, 16]}>
          {filteredPosts.map((post) => (
            <Col key={post.id} xs={24} sm={12} md={8}>
              <Card
                hoverable
                onClick={() => navigate(`/posts/${post.id}`)} // chuyển trang chi tiết
                cover={
                  <img
                    src={post.imageUrl || PLACEHOLDER}
                    alt={post.title}
                    style={{ width: "100%", height: 180, objectFit: "cover" }}
                    onError={(e) => (e.currentTarget.src = PLACEHOLDER)}
                  />
                }
              >
                <Meta
                  title={post.title}
                  description={post.content?.slice(0, 100) + "..."}
                />
              </Card>
            </Col>
          ))}
        </Row>
      )}
    </div>
  );
}
