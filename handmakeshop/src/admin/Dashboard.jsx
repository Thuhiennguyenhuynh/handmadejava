import React, { useEffect, useState } from "react";
import axios from "axios";
import {
  getAllProducts,
  getAllPosts,
  getAllCategories,
  getAllBanners,
} from "../services/ApiServices";

export default function AdminDashboard() {
  const [users, setUsers] = useState([]);
  const [counts, setCounts] = useState({ users: 0, products: 0, posts: 0, categories: 0, banners: 0 });
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const fetchData = async () => {
      setLoading(true);
      setError(null);
      try {
        const adminToken = localStorage.getItem("adminToken") || localStorage.getItem("token") || localStorage.getItem("userToken");
        const headers = adminToken ? { Authorization: `Bearer ${adminToken}` } : {};

        const [usersRes, productsRes, postsRes, categoriesRes, bannersRes] = await Promise.all([
          axios
            .get("http://localhost:8081/api/auth/users", { headers })
            .then((r) => r.data)
            .catch(() => []),
          getAllProducts().catch(() => []),
          getAllPosts().catch(() => []),
          getAllCategories().catch(() => []),
          getAllBanners().catch(() => []),
        ]);

        const usersList = Array.isArray(usersRes) ? usersRes : [];
        setUsers(usersList);

        setCounts({
          users: usersList.length,
          products: Array.isArray(productsRes) ? productsRes.length : (productsRes?.totalElements || 0),
          posts: Array.isArray(postsRes) ? postsRes.length : 0,
          categories: Array.isArray(categoriesRes) ? categoriesRes.length : 0,
          banners: Array.isArray(bannersRes) ? bannersRes.length : 0,
        });
      } catch (err) {
        console.error("Lỗi khi gọi API dashboard", err);
        setError("Lỗi khi tải dữ liệu dashboard");
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, []);

  return (
    <div>
      <h2>Admin Dashboard</h2>

      {loading ? (
        <p>Đang tải...</p>
      ) : error ? (
        <p style={{ color: "red" }}>{error}</p>
      ) : (
        <>
          <div style={{ display: "flex", gap: 16, marginBottom: 16 }}>
            <Card title="Users" value={counts.users} />
            <Card title="Products" value={counts.products} />
            <Card title="Posts" value={counts.posts} />
            <Card title="Categories" value={counts.categories} />
            <Card title="Banners" value={counts.banners} />
          </div>

          <h3>Recent users</h3>
          {users.length === 0 ? (
            <p>Không có người dùng nào.</p>
          ) : (
            <ul>
              {users.slice(0, 10).map((user) => (
                <li key={user.id}>
                  {user.username} - {user.role}
                </li>
              ))}
            </ul>
          )}
        </>
      )}
    </div>
  );
}

function Card({ title, value }) {
  return (
    <div style={{ padding: 12, background: "#fff", borderRadius: 8, boxShadow: "0 1px 4px rgba(0,0,0,0.08)", minWidth: 120 }}>
      <div style={{ fontSize: 12, color: "#666" }}>{title}</div>
      <div style={{ fontSize: 22, fontWeight: "bold" }}>{value}</div>
    </div>
  );
}
