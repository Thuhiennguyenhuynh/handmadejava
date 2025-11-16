import React, { useEffect, useState } from "react";
import {
  Row, Col, Select, Button, Pagination, Spin, Empty, message,
} from "antd";
import {
  getAllProducts,
  getAllCategories,
  getProductsByCategoryPaged,
  addToCart,
} from "../services/ApiServices";
import ProductCard from "../components/ProductCard";
import { useNavigate } from "react-router-dom";

const { Option } = Select;

export default function ProductList() {
  const navigate = useNavigate();

  const [products, setProducts] = useState([]);
  const [categories, setCategories] = useState([]);
  const [catId, setCatId] = useState(null);
  const [sort, setSort] = useState(null);
  const [loading, setLoading] = useState(true);
  const [pageObj, setPageObj] = useState({
    content: [],
    totalElements: 0,
    number: 0,
    totalPages: 0,
  });
  const [page, setPage] = useState(0);
  const [size] = useState(12);

  useEffect(() => {
    const fetch = async () => {
      setLoading(true);
      try {
        const cats = await getAllCategories();
        setCategories(cats);

        if (catId) {
          const data = await getProductsByCategoryPaged(catId, page, size);
          setPageObj(data);
          setProducts(data.content || []);
        } else {
          const all = await getAllProducts();
          setProducts(all);
          const start = page * size;
          const content = all.slice(start, start + size);
          setPageObj({
            content,
            totalElements: all.length,
            number: page,
            totalPages: Math.ceil(all.length / size),
          });
        }
      } catch (err) {
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    fetch();
  }, [catId, page, size]);

  const handleAddToCart = async (product) => {
    try {
      const userId = localStorage.getItem("userId");
      if (!userId) {
        message.error("Bạn cần đăng nhập trước khi thêm giỏ hàng");
        return;
      }

      await addToCart(userId, product.id, 1);
      message.success(`Đã thêm vào giỏ: ${product.name}`);
    } catch (e) {
      console.error(e);
      message.error("Lỗi khi thêm vào giỏ");
    }
  };

  const handleBuyNow = (product) => {
    navigate(`/checkout?productId=${product.id}`);
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>Danh sách sản phẩm</h2>

      <div style={{ display: "flex", gap: 12, marginBottom: 16 }}>
        <Select
          allowClear
          placeholder="Chọn danh mục"
          value={catId}
          onChange={(v) => { setCatId(v); setPage(0); }}
          style={{ width: 220 }}
        >
          {categories.map((c) => (
            <Option key={c.id} value={c.id}>{c.name}</Option>
          ))}
        </Select>

        <Select
          allowClear
          placeholder="Sắp xếp"
          value={sort}
          onChange={setSort}
          style={{ width: 180 }}
        >
          <Option value="price_asc">Giá thấp → cao</Option>
          <Option value="price_desc">Giá cao → thấp</Option>
        </Select>

        <Button onClick={() => { setCatId(null); setSort(null); setPage(0) }}>
          Hủy lọc
        </Button>
      </div>

      {loading ? (
        <div style={{ textAlign: "center", padding: 60 }}>
          <Spin size="large" />
        </div>
      ) : products.length === 0 ? (
        <Empty description="Không có sản phẩm" />
      ) : (
        <>
          <Row gutter={[16, 16]}>
            {products.map((p) => (
              <Col key={p.id} xs={24} sm={12} md={8} lg={6}>
                <ProductCard
                  product={p}
                  onAddToCart={handleAddToCart}
                  onBuyNow={handleBuyNow}
                />
              </Col>
            ))}
          </Row>

          <div style={{ textAlign: "center", marginTop: 20 }}>
            <Pagination
              current={page + 1}
              pageSize={size}
              total={pageObj.totalElements}
              onChange={(p) => setPage(p - 1)}
              showSizeChanger={false}
            />
          </div>
        </>
      )}
    </div>
  );
}
