  import React from "react";
  import { Link } from "react-router-dom";

  const PLACEHOLDER = "https://via.placeholder.com/400x300?text=No+Image";

  export default function ProductCard({ product, onAddToCart, onBuyNow }) {
    const image = product.imageUrl || PLACEHOLDER;
    const finalPrice = product.finalPrice ?? product.price;

    return (
      <div className="card h-100 border-0 shadow-sm product-card" style={{
        borderRadius: '12px',
        backgroundColor:'#e6d5c1',
        transition:'transform 0.3s'
      }}>
        <div className="overflow-hidden" style={{ borderTopLeftRadius: '12px', borderTopRightRadius: '12px' }}>
          <img
            src={image}
            className="card-img-top product-img"
            alt={product.name}
            style={{ height: 200, objectFit: "cover", transition: "transform 0.3s" }}
            onError={e => (e.currentTarget.src = PLACEHOLDER)}
          />
        </div>

        <div className="card-body d-flex flex-column">
          <h5 className="card-title" style={{ color:'#5b3a29' }}>
            <Link to={`/products/${product.id}`} className="text-decoration-none text-dark">{product.name}</Link>
          </h5>

          <p className="card-text mb-3" style={{ color:'#5b3a29' }}>
            {product.discount > 0 ? (
              <>
                <span className="fw-bold">{Number(finalPrice).toLocaleString()} đ</span>
                <span className="text-muted text-decoration-line-through ms-2">{Number(product.price).toLocaleString()} đ</span>
              </>
            ) : (
              <span className="fw-bold">{Number(product.price).toLocaleString()} đ</span>
            )}
          </p>

          <div className="mt-auto d-flex gap-2">
            <button className="btn btn-warning flex-fill fw-bold" onClick={() => onAddToCart(product)}>Thêm vào giỏ</button>
            <button className="btn btn-outline-dark flex-fill fw-bold" onClick={() => onBuyNow(product)}>Mua ngay</button>
          </div>
        </div>

        <style>{`
          .product-card:hover {
            transform: translateY(-6px);
          }
          .product-card:hover .product-img {
            transform: scale(1.05);
          }
          .btn-warning {
            background-color: #c28550;
            border-color: #c28550;
            color: white;
            transition: transform 0.2s, background-color 0.2s;
          }
          .btn-warning:hover {
            background-color: #d09b72;
            transform: scale(1.05);
          }
          .btn-outline-dark {
            transition: transform 0.2s;
          }
          .btn-outline-dark:hover {
            transform: scale(1.05);
            background-color: #5b3a29;
            color: white;
          }
        `}</style>
      </div>
    );
  }
