import { useState } from "react";
import { adminForgotPassword } from "../services/AdminServices";

export default function ForgotPassword() {
  const [email, setEmail] = useState("");

  const handleSubmit = async () => {
    try {
      await adminForgotPassword(email);
      alert("Vui lòng kiểm tra email để reset mật khẩu!");
    } catch {
      alert("Email không tồn tại!");
    }
  };

  return (
    <div className="forgot-password">
      <h2>Quên mật khẩu</h2>
      <input placeholder="Email" value={email} onChange={e => setEmail(e.target.value)} />
      <button onClick={handleSubmit}>Gửi email</button>
    </div>
  );
}
