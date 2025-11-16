import { Outlet } from "react-router-dom";
import { getAdminToken, adminLogout ,getAdminInfo} from "../services/AdminServices";



export default function AdminLayout() {
  const token = getAdminToken();
   const admin = getAdminInfo();

  if (!token) return window.location.href = "/admin/login";

  return (
    <div className="d-flex vh-100">
      {/* Sidebar */}
      <nav className="bg-dark text-white d-flex flex-column p-3" style={{ width: "220px" }}>
        <h2 className="text-center mb-4">Admin Panel</h2>

        <ul className="nav flex-column mb-4">
          <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/dashboard">Dashboard</a>
          </li>
           <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/banners">Banners</a>
          </li>
          <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/products">Products</a>
          </li>
          <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/categories">Categories</a>
          </li>
          <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/posts">Posts</a>
          </li>
            <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/carts">Carts</a>
          </li>
          <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/orders">Orders</a>
          </li>

          <li className="nav-item mb-1">
            <a className="nav-link text-white" href="/admin/users">Users</a>
          </li>
        </ul>

            {/* Thông tin đăng nhập */}
        <div className="text-white">
            Logged in as 
            <br />
        <p></p> {/* admin.sub = email/username */}
        </div>
        <button
          className="btn btn-danger mt-auto"
          onClick={() => { adminLogout(); window.location.href = "/admin/login"; }}
        >
          Logout
        </button>
      </nav>

      {/* Content */}
      <main className="flex-fill p-4 bg-light overflow-auto">
        <Outlet />
      </main>
    </div>
  );
}
