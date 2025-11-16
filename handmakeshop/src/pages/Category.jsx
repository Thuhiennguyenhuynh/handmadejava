import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import {
  getProductsByCategory,
  getAllCategories,
} from "../services/ApiServices";
import ProductCard from "../components/ProductCard";

export default function CategoryPage() {
  const { id } = useParams(); // Lấy categoryId
  const [category, setCategory] = useState(null);
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const loadCategory = async () => {
      setLoading(true);
      try {
        // Lấy danh mục
        const categories = await getAllCategories();
        const found = categories.find((c) => c.id === Number(id));
        setCategory(found);

        // Lấy sản phẩm theo danh mục
        const productList = await getProductsByCategory(id);
        setProducts(productList);
      } catch (err) {
        console.error("ERROR:", err);
      } finally {
        setLoading(false);
      }
    };

    loadCategory();
  }, [id]);

  if (loading) {
    return (
      <div className="text-center py-5">
        <div className="spinner-border text-warning"></div>
      </div>
    );
  }

  return (
    <div className="container py-5" style={{ minHeight: "70vh" }}>
      {/* Tiêu đề */}
      <h2 className="section-title mb-4">
        {category ? category.name : "Danh mục"}
      </h2>

      {/* Danh sách sản phẩm */}
      <div className="row g-4">
        {products.length === 0 ? (
          <p className="text-muted">Không có sản phẩm nào.</p>
        ) : (
          products.map((p) => (
            <div key={p.id} className="col-12 col-sm-6 col-md-4 col-lg-3">
              <ProductCard product={p} />
            </div>
          ))
        )}
      </div>

      <style>{`
        .section-title {
          color: #5b3a29;
          border-bottom: 2px solid #c28550;
          display: inline-block;
          padding-bottom: 4px;
          font-weight: 600;
        }
      `}</style>
    </div>
  );
}