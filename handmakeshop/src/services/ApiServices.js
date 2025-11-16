// src/services/ApiServices.js
import axios from "axios";

const API_BASE_URL = "http://localhost:8081/api";

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: { "Content-Type": "application/json" },
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem("adminToken") || localStorage.getItem("userToken");
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

// products
export const getAllProducts = async () => {
  const res = await api.get("/products");
  return res.data;
};

export const getProductById = async (id) => {
  const res = await api.get(`/products/${id}`);
  return res.data;
};

export const getLatestProducts = async () => {
  const res = await api.get("/products/latest");
  return res.data;
};

export const getDiscountProducts = async () => {
  const res = await api.get("/products/discount");
  return res.data;
};

export const getProductsByCategory = async (categoryId) => {
  const res = await api.get(`/products/category/${categoryId}`);
  return res.data;
};


// Thêm vào ApiServices.js
export const addToCart = async (productId, quantity = 1) => {
  const res = await api.post("/carts/add", { productId, quantity });
  return res.data;
};


// paged (returns Page object)
export const getProductsByCategoryPaged = async (categoryId, page = 0, size = 12) => {
  const res = await api.get(`/products/category/${categoryId}/paged?page=${page}&size=${size}`);
  return res.data;
};

// related
export const getRelatedProducts = async (productId) => {
  const res = await api.get(`/products/${productId}/related`);
  return res.data;
};

// categories, banners, posts (existing)
export const getAllCategories = async () => {
  const res = await api.get("/categories");
  return res.data;
};

export const getAllBanners = async () => {
  const res = await api.get("/banners");
  return res.data;
};

export const getAllPosts = async () => {
  const res = await api.get("/posts");
  return res.data;
};

// Hàm lấy bài viết theo id
// src/services/ApiServices.js
export const getPostById = async (id) => {
  const res = await api.get(`/posts/${id}`); // dùng axios instance 'api' đã set baseURL
  return res.data;
};



// ================== AUTH ==================
export const loginApi = async (username, password) => {
  // axios instance "api" đã set baseURL = http://localhost:8081/api
  // nhưng login endpoint là /auth/login
  const res = await api.post("/auth/login", { username, password });
  // backend có thể trả plain string token OR object { token: '...' }
  const data = res.data;
  if (typeof data === "string") return data;
  if (data && data.token) return data.token;
  // nếu backend trả object chứa token khác tên, return whole object
  return data;
};

export const registerApi = async (payload) => {
  // payload: { username, password, name, email, address, phoneNumber }
  const res = await api.post("/auth/register", payload);
  // register currently returns token string in your UserServiceImpl
  const data = res.data;
  if (typeof data === "string") return data;
  if (data && data.token) return data.token;
  return data;
};
