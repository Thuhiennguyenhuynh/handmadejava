import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { getAllCategories } from "../services/ApiServices";

export default function CategoriesList() {
  const [categories, setCategories] = useState([]);

  useEffect(() => {
    getAllCategories()
      .then((res) => setCategories(res))
      .catch((err) => console.error(err));
  }, []);

  return (
    <div className="container py-5" style={{ minHeight: "70vh" }}>
      <h2 className="section-title mb-4">Danh mục sản phẩm</h2>

      <div className="row g-4">
        {categories.map((cat) => (
          <div key={cat.id} className="col-12 col-sm-6 col-md-4 col-lg-3">
            <Link
              to={`/categories/${cat.id}`}
              className="text-decoration-none"
            >
              <div
                className="hover-card"
                style={{
                  backgroundColor: "#fff6f0",
                  padding: "20px",
                  borderRadius: "12px",
                  textAlign: "center",
                  boxShadow: "0 3px 6px rgba(0,0,0,0.1)",
                  transition: "0.2s",
                }}
              >
                <h5 style={{ color: "#5b3a29", fontWeight: 600 }}>
                  {cat.name}
                </h5>
                <p className="text-muted small">{cat.description}</p>
              </div>
            </Link>
          </div>
        ))}
      </div>

      <style>{`
        .section-title {
          color: #5b3a29;
          border-bottom: 2px solid #c28550;
          display: inline-block;
          padding-bottom: 4px;
          font-weight: 600;
        }
        .hover-card:hover {
          transform: translateY(-4px);
          box-shadow: 0 6px 10px rgba(0,0,0,0.15);
        }
      `}</style>
    </div>
  );
}