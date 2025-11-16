import axios from "axios";
// import { jwtDecode } from "jwt-decode";
const API_URL = "http://localhost:8081/api/auth";

export const adminLogin = async (username, password) => {
  try {
    const res = await axios.post(
      `${API_URL}/login`,
      { username, password },
      { withCredentials: true }
    );

    // Backend trả token trực tiếp (string)
    const token = typeof res.data === "string" ? res.data : res.data.token;
    if (token) localStorage.setItem("adminToken", token);

    return token;
  } catch (err) {
    throw err.response?.data || { error: "Login failed" };
  }
  
};
// ✅ Lấy thông tin admin từ token
export const getAdminInfo = () => {
  const token = getAdminToken();
  if (!token) return null;

  try {
    return jwtDecode(token); // => { sub: "...", role: "...", ... }
  } catch (e) {
    return null;
  }
};

export const adminLogout = () => {
  localStorage.removeItem("adminToken");
};

export const getAdminToken = () => localStorage.getItem("adminToken");
