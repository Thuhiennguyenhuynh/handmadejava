import React, { useEffect, useState } from "react";
import { Link, useLocation, useNavigate } from "react-router-dom";
import axios from "axios";

export default function AdvancedSearch() {
  const navigate = useNavigate();
  const query = new URLSearchParams(useLocation().search);
  const initialKeyword = query.get("keyword") || "";
  const initialCategory = query.get("category") || "";
  const initialPage = parseInt(query.get("page") || "1");

  const [products, setProducts] = useState([]);
  const [categories, setCategories] = useState([]);
  const [keyword, setKeyword] = useState(initialKeyword);
  const [category, setCategory] = useState(initialCategory);
  const [page, setPage] = useState(initialPage);
  const [totalPages, setTotalPages] = useState(1);

  // Lấy danh mục
  const fetchCategories = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/categories");
      setCategories(res.data);
    } catch (err) {
      console.error("Lỗi lấy danh mục:", err);
    }
  };

  // Lấy sản phẩm theo keyword, category, page
  const fetchProducts = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/products/search", {
        params: { keyword, categoryId: category, page, size: 8 },
      });
      setProducts(res.data.content || res.data); // tùy API trả về
      setTotalPages(res.data.totalPages || 1);
    } catch (err) {
      console.error("Lỗi tìm sản phẩm:", err);
    }
  };

  useEffect(() => {
    fetchCategories();
  }, []);

  useEffect(() => {
    fetchProducts();
    // Cập nhật URL query string
    const params = new URLSearchParams();
    if (keyword) params.set("keyword", keyword);
    if (category) params.set("category", category);
    if (page) params.set("page", page);
    navigate(`/products/search?${params.toString()}`, { replace: true });
  }, [keyword, category, page]);

  const handleSearch = (e) => {
    e.preventDefault();
    setPage(1); // reset page khi tìm mới
    fetchProducts();
  };

  const handlePageChange = (newPage) => {
    setPage(newPage);
  };

  return (
    <div className="container my-4">
      <h3>Kết quả tìm kiếm</h3>

      {/* Form tìm kiếm + filter */}
      <form className="row g-3 mb-4" onSubmit={handleSearch}>
        <div className="col-md-6">
          <input
            type="text"
            className="form-control"
            placeholder="Tìm sản phẩm..."
            value={keyword}
            onChange={(e) => setKeyword(e.target.value)}
          />
        </div>
        <div className="col-md-4">
          <select
            className="form-select"
            value={category}
            onChange={(e) => setCategory(e.target.value)}
          >
            <option value="">-- Tất cả danh mục --</option>
            {categories.map(c => (
              <option key={c.id} value={c.id}>{c.name}</option>
            ))}
          </select>
        </div>
        <div className="col-md-2">
          <button className="btn btn-primary w-100" type="submit">Tìm</button>
        </div>
      </form>

      {/* Sản phẩm */}
      <div className="row">
        {products.length === 0 ? (
          <p>Không tìm thấy sản phẩm</p>
        ) : (
          products.map(p => (
            <div key={p.id} className="col-md-3 mb-3">
              <Link to={`/products/${p.id}`}>
                <div className="card h-100">
                  <img src={p.imageUrl} className="card-img-top" alt={p.name} />
                  <div className="card-body">
                    <h6>{p.name}</h6>
                    <p>{Number(p.finalPrice ?? p.price).toLocaleString()} đ</p>
                  </div>
                </div>
              </Link>
            </div>
          ))
        )}
      </div>

      {/* Phân trang */}
      {totalPages > 1 && (
        <nav className="mt-4">
          <ul className="pagination justify-content-center">
            {[...Array(totalPages)].map((_, idx) => (
              <li
                key={idx}
                className={`page-item ${page === idx + 1 ? "active" : ""}`}
              >
                <button className="page-link" onClick={() => handlePageChange(idx + 1)}>
                  {idx + 1}
                </button>
              </li>
            ))}
          </ul>
        </nav>
      )}
    </div>
  );
}
