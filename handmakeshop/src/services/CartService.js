// src/services/CartService.js
import api from "./ApiServices"; // dùng axios instance chung

// Lấy giỏ hàng của user
export const getCart = async (userId) => {
  const res = await api.get(`/cart/${userId}`);
  return res.data;
};

// Thêm sản phẩm vào giỏ
export const addToCart = async (userId, productId, quantity = 1) => {
  const res = await api.post(`/cart/${userId}/add`, null, {
    params: { productId, quantity },
  });
  return res.data;
};

// Xóa sản phẩm khỏi giỏ
export const removeFromCart = async (userId, productId) => {
  const res = await api.delete(`/cart/${userId}/remove/${productId}`);
  return res.data;
};

// Clear toàn bộ giỏ
export const clearCart = async (userId) => {
  const res = await api.delete(`/cart/${userId}/clear`);
  return res.data;
};
