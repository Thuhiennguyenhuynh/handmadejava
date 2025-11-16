import React, { useEffect, useState } from "react";
import { useLocation, Link } from "react-router-dom";
import axios from "axios";

export default function SearchResults() {
  const query = new URLSearchParams(useLocation().search);
  const keyword = query.get("keyword") || "";
  const [products, setProducts] = useState([]);

  useEffect(() => {
    const fetchProducts = async () => {
      try {
        const res = await axios.get(`http://localhost:8081/api/products/search`, {
          params: { keyword },
        });
        setProducts(res.data);
      } catch (err) {
        console.error("Lỗi khi tìm kiếm sản phẩm:", err);
      }
    };
    if (keyword) fetchProducts();
  }, [keyword]);

  return (
    <div className="container my-4">
      <h3>Kết quả tìm kiếm: "{keyword}"</h3>
      <div className="row">
        {products.length === 0 ? (
          <p>Không tìm thấy sản phẩm</p>
        ) : (
          products.map(p => (
            <div key={p.id} className="col-md-3 mb-3">
              <Link to={`/products/${p.id}`}>
                <div className="card">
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
    </div>
  );
}
