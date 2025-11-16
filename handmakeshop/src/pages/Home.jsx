import React, { useEffect, useState } from "react";
import Banner from "../components/Carousel";
import {
  getAllCategories,
  getLatestProducts,
  getDiscountProducts,
  getProductsByCategory,
} from "../services/ApiServices";
import ProductCard from "../components/ProductCard";
import { useNavigate } from "react-router-dom";

export default function Home() {
  const navigate = useNavigate();

  const [latest, setLatest] = useState([]);
  const [discount, setDiscount] = useState([]);
  const [categories, setCategories] = useState([]);
  const [categoryProducts, setCategoryProducts] = useState({});
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchData = async () => {
      setLoading(true);
      try {
        const [latestData, discountData, cats] = await Promise.all([
          getLatestProducts(),
          getDiscountProducts(),
          getAllCategories(),
        ]);

        setLatest(latestData);
        setDiscount(discountData);
        setCategories(cats);

        const cp = {};
        for (const c of cats) {
          const products = await getProductsByCategory(c.id);
          cp[c.id] = products.slice(0, 4);
        }
        setCategoryProducts(cp);
      } catch (err) {
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, []);

  // ⭐ NÚT THÊM GIỎ
  const handleAddToCart = (product) => {
    navigate(`/cart?add=${product.id}`);
  };

  // ⭐ NÚT MUA NGAY
  const handleBuyNow = (product) => {
    navigate(`/checkout?productId=${product.id}`);
  };

  if (loading)
    return (
      <div className="text-center py-5">
        <div className="spinner-border text-warning" role="status">
          <span className="visually-hidden">Loading...</span>
        </div>
      </div>
    );

  return (
    <div style={{ backgroundColor: "#f9f5f0", minHeight: "100vh" }}>
      {/* Banner */}
      <Banner />

      {/* INTRO */}
      <section className="container py-5 text-center">
        <h1 className="display-5 fw-bold" style={{ color: "#5b3a29" }}>
          Chào mừng đến với Handmade Store
        </h1>
        <p
          className="lead text-muted mt-3"
          style={{ maxWidth: "700px", margin: "0 auto" }}
        >
          Khám phá những sản phẩm thủ công độc đáo, được làm bằng tình yêu và sự
          tỉ mỉ.
        </p>
        <p
          className="lead text-muted"
          style={{ maxWidth: "700px", margin: "0 auto" }}
        >
          Mỗi sản phẩm là một câu chuyện riêng, mang phong cách và dấu ấn cá
          nhân.
        </p>
      </section>

      {/* SẢN PHẨM MỚI */}
      <section className="container py-5">
        <h2 className="section-title mb-4">Sản phẩm mới</h2>
        <div className="row g-4">
          {latest.map((p) => (
            <div key={p.id} className="col-12 col-sm-6 col-md-4 col-lg-3">
              <ProductCard
                product={p}
                onAddToCart={handleAddToCart}
                onBuyNow={handleBuyNow}
              />
            </div>
          ))}
        </div>
      </section>

      {/* SẢN PHẨM KHUYẾN MÃI */}
      <section
        className="container py-5"
        style={{
          backgroundColor: "#fff6f0",
          borderRadius: "15px",
          marginBottom: "40px",
        }}
      >
        <h2 className="section-title mb-4 text-center">
          Sản phẩm khuyến mãi
        </h2>
        <div className="row g-4 justify-content-center">
          {discount.map((p) => (
            <div key={p.id} className="col-12 col-sm-6 col-md-4 col-lg-3">
              <ProductCard
                product={p}
                onAddToCart={handleAddToCart}
                onBuyNow={handleBuyNow}
              />
            </div>
          ))}
        </div>
      </section>

      {/* THEO DANH MỤC */}
      {categories.map((cat) => (
        <section key={cat.id} className="container py-5">
          <h2 className="section-title mb-4">{cat.name}</h2>
          <div className="row g-4">
            {(categoryProducts[cat.id] || []).map((p) => (
              <div key={p.id} className="col-12 col-sm-6 col-md-4 col-lg-3">
                <ProductCard
                  product={p}
                  onAddToCart={handleAddToCart}
                  onBuyNow={handleBuyNow}
                />
              </div>
            ))}
          </div>
        </section>
      ))}

      {/* FOOTER */}
      <footer
        className="text-center py-4 text-muted"
        style={{ backgroundColor: "#5b3a29", color: "#fff" }}
      >
        &copy; {new Date().getFullYear()} Handmade Store. Mỗi sản phẩm là một
        câu chuyện riêng.
      </footer>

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
