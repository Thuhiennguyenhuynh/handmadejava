// // src/admin/ProductManage.jsx
// import React, { useEffect, useState } from "react";
// import axios from "axios";
// import { getAdminToken } from "../services/AdminServices";
// import { Modal, Button, Form, Table, Image } from "react-bootstrap";

// export default function ProductManage() {
//   const [products, setProducts] = useState([]);
//   const [categories, setCategories] = useState([]);
//   const [showModal, setShowModal] = useState(false);
//   const [editProduct, setEditProduct] = useState(null);
//   const [keyword, setKeyword] = useState("");

//   const token = getAdminToken();

//   const fetchProducts = async () => {
//     try {
//       const res = await axios.get("http://localhost:8081/api/products", {
//         headers: { Authorization: `Bearer ${token}` },
//       });
//       setProducts(res.data);
//     } catch (err) {
//       console.error(err);
//       alert("Không lấy được dữ liệu sản phẩm!");
//     }
//   };

//   const fetchCategories = async () => {
//     try {
//       const res = await axios.get("http://localhost:8081/api/categories", {
//         headers: { Authorization: `Bearer ${token}` },
//       });
//       setCategories(res.data);
//     } catch (err) {
//       console.error(err);
//       alert("Không lấy được danh mục!");
//     }
//   };

//   useEffect(() => {
//     fetchProducts();
//     fetchCategories();
//   }, []);

//   const handleShowModal = (product = null) => {
//     setEditProduct(product);
//     setShowModal(true);
//   };
//   const handleCloseModal = () => {
//     setEditProduct(null);
//     setShowModal(false);
//   };

//   const handleSubmit = async (e) => {
//     e.preventDefault();
//     const form = e.target;

//     // FormData cho upload file
//     const formData = new FormData();
// formData.append("name", form.name.value);
// formData.append("description", form.description.value);
// formData.append("price", form.price.value);
// formData.append("quantity", form.quantity.value);
// formData.append("categoryId", form.categoryId.value);

// if (form.imageFile.files[0]) {
//   formData.append("imageFile", form.imageFile.files[0]);
// }


//     try {
//       if (editProduct) {
//         await axios.put(
//           `http://localhost:8081/api/products/${editProduct.id}`,
//           formData,
//           {
//             headers: {
//               Authorization: `Bearer ${token}`,
//               "Content-Type": "multipart/form-data",
//             },
//           }
//         );
//         alert("Cập nhật sản phẩm thành công!");
//       } else {
//         await axios.post("http://localhost:8081/api/products", formData, {
//           headers: {
//             Authorization: `Bearer ${token}`,
//             "Content-Type": "multipart/form-data",
//           },
//         });
//         alert("Thêm sản phẩm thành công!");
//       }
//       handleCloseModal();
//       fetchProducts();
//     } catch (err) {
//       console.error(err);
//       alert("Lỗi khi lưu sản phẩm!");
//     }
//   };

//   const handleDelete = async (id) => {
//     if (!window.confirm("Bạn chắc muốn xóa?")) return;
//     try {
//       await axios.delete(`http://localhost:8081/api/products/${id}`, {
//         headers: { Authorization: `Bearer ${token}` },
//       });
//       fetchProducts();
//     } catch (err) {
//       console.error(err);
//       alert("Xóa sản phẩm thất bại!");
//     }
//   };

//   const handleSearch = async () => {
//     try {
//       const res = await axios.get(
//         `http://localhost:8081/api/products/search?keyword=${keyword}`,
//         { headers: { Authorization: `Bearer ${token}` } }
//       );
//       setProducts(res.data);
//     } catch (err) {
//       console.error(err);
//       alert("Tìm kiếm thất bại!");
//     }
//   };

//   return (
//     <div className="container mt-4">
//       <h2>Quản lý sản phẩm</h2>

//       <div className="d-flex justify-content-between mb-3">
//         <div className="input-group w-50">
//           <input
//             type="text"
//             className="form-control"
//             placeholder="Tìm sản phẩm..."
//             value={keyword}
//             onChange={(e) => setKeyword(e.target.value)}
//           />
//           <button className="btn btn-primary" onClick={handleSearch}>
//             Tìm
//           </button>
//         </div>
//         <button className="btn btn-success" onClick={() => handleShowModal()}>
//           Thêm sản phẩm
//         </button>
//       </div>

//       <Table striped bordered hover>
//         <thead>
//           <tr>
//             <th>STT</th>
//             <th>ID</th>
//             <th>Ảnh</th>
//             <th>Tên</th>
//             <th>Giá</th>
//             <th>Số lượng</th>
//             <th>Danh mục</th>
//             <th>Mô tả</th>
//             <th>Hành động</th>
//           </tr>
//         </thead>
//         <tbody>
//           {products.map((p, idx) => (
//             <tr key={p.id}>
//               <td>{idx + 1}</td>
//               <td>{p.id}</td>
//               <td>
//                 {p.imageUrl ? (
//                   <Image src={p.imageUrl} thumbnail width={80} />
//                 ) : (
//                   "Chưa có"
//                 )}
//               </td>
//               <td>{p.name}</td>
//               <td>{p.price}</td>
//               <td>{p.quantity}</td>
//               <td>{p.category?.name || "Không có"}</td>
//               <td>{p.description}</td>
//               <td>
//                 <button
//                   className="btn btn-warning btn-sm me-2"
//                   onClick={() => handleShowModal(p)}
//                 >
//                   Sửa
//                 </button>
//                 <button
//                   className="btn btn-danger btn-sm"
//                   onClick={() => handleDelete(p.id)}
//                 >
//                   Xóa
//                 </button>
//               </td>
//             </tr>
//           ))}
//         </tbody>
//       </Table>

//       {/* Modal */}
//       <Modal show={showModal} onHide={handleCloseModal}>
//         <Form onSubmit={handleSubmit}>
//           <Modal.Header closeButton>
//             <Modal.Title>{editProduct ? "Sửa sản phẩm" : "Thêm sản phẩm"}</Modal.Title>
//           </Modal.Header>
//           <Modal.Body>
//             <Form.Group className="mb-3">
//               <Form.Label>Tên sản phẩm</Form.Label>
//               <Form.Control
//                 type="text"
//                 name="name"
//                 defaultValue={editProduct?.name || ""}
//                 required
//               />
//             </Form.Group>

//             <Form.Group className="mb-3">
//               <Form.Label>Mô tả</Form.Label>
//               <Form.Control
//                 type="text"
//                 name="description"
//                 defaultValue={editProduct?.description || ""}
//               />
//             </Form.Group>

//             <Form.Group className="mb-3">
//               <Form.Label>Giá</Form.Label>
//               <Form.Control
//                 type="number"
//                 name="price"
//                 step="0.01"
//                 defaultValue={editProduct?.price || ""}
//                 required
//               />
//             </Form.Group>

//             <Form.Group className="mb-3">
//               <Form.Label>Số lượng</Form.Label>
//               <Form.Control
//                 type="number"
//                 name="quantity"
//                 defaultValue={editProduct?.quantity || ""}
//                 required
//               />
//             </Form.Group>

//             {/* Dropdown category */}
//             <Form.Group className="mb-3">
//               <Form.Label>Danh mục</Form.Label>
//               <Form.Select
//                 name="categoryId"
//                 defaultValue={editProduct?.categoryId || ""}
//                 required
//               >
//                 <option value="">-- Chọn danh mục --</option>
//                 {categories.map((c) => (
//                   <option key={c.id} value={c.id}>
//                     {c.name}
//                   </option>
//                 ))}
//               </Form.Select>
//             </Form.Group>

//             {/* Upload ảnh */}
//             <Form.Group className="mb-3">
//               <Form.Label>Ảnh sản phẩm</Form.Label>
//               <Form.Control type="file" name="imageFile" accept="image/*" />
//               {editProduct?.imageUrl && (
//                 <div className="mt-2">
//                   <Image src={editProduct.imageUrl} thumbnail width={100} />
//                 </div>
//               )}
//             </Form.Group>
//           </Modal.Body>

//           <Modal.Footer>
//             <Button variant="secondary" onClick={handleCloseModal}>
//               Hủy
//             </Button>
//             <Button type="submit" variant="primary">
//               Lưu
//             </Button>
//           </Modal.Footer>
//         </Form>
//       </Modal>
//     </div>
//   );
// }


// src/admin/ProductManage.jsx
import React, { useEffect, useState } from "react";
import axios from "axios";
import { getAdminToken } from "../services/AdminServices";
import { Modal, Button, Form, Table, Image } from "react-bootstrap";

export default function ProductManage() {
  const [products, setProducts] = useState([]);
  const [categories, setCategories] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editProduct, setEditProduct] = useState(null);
  const [keyword, setKeyword] = useState("");

  const token = getAdminToken();

  // Lấy tất cả sản phẩm
  const fetchProducts = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/products", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setProducts(res.data);
    } catch (err) {
      console.error(err);
      alert("Không lấy được dữ liệu sản phẩm!");
    }
  };

  // Lấy danh mục
  const fetchCategories = async () => {
    try {
      const res = await axios.get("http://localhost:8081/api/categories", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setCategories(res.data);
    } catch (err) {
      console.error(err);
      alert("Không lấy được danh mục!");
    }
  };

  useEffect(() => {
    fetchProducts();
    fetchCategories();
  }, []);

  // Hiện/ẩn modal
  const handleShowModal = (product = null) => {
    setEditProduct(product);
    setShowModal(true);
  };
  const handleCloseModal = () => {
    setEditProduct(null);
    setShowModal(false);
  };

  // Thêm/sửa sản phẩm
  const handleSubmit = async (e) => {
    e.preventDefault();
    const form = e.target;

    const formData = new FormData();
    formData.append("name", form.name.value);
    formData.append("description", form.description.value);
    formData.append("price", form.price.value);
    formData.append("quantity", form.quantity.value);
    formData.append("categoryId", form.categoryId.value);
    formData.append("discount", form.discount.value || 0);

    if (form.imageFile.files[0]) {
      formData.append("imageFile", form.imageFile.files[0]);
    }

    try {
      if (editProduct) {
        await axios.put(
          `http://localhost:8081/api/products/${editProduct.id}`,
          formData,
          {
            headers: {
              Authorization: `Bearer ${token}`,
              "Content-Type": "multipart/form-data",
            },
          }
        );
        alert("Cập nhật sản phẩm thành công!");
      } else {
        await axios.post(
          "http://localhost:8081/api/products",
          formData,
          {
            headers: {
              Authorization: `Bearer ${token}`,
              "Content-Type": "multipart/form-data",
            },
          }
        );
        alert("Thêm sản phẩm thành công!");
      }
      handleCloseModal();
      fetchProducts();
    } catch (err) {
      console.error(err);
      alert("Lỗi khi lưu sản phẩm!");
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Bạn chắc muốn xóa?")) return;
    try {
      await axios.delete(`http://localhost:8081/api/products/${id}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchProducts();
    } catch (err) {
      console.error(err);
      alert("Xóa sản phẩm thất bại!");
    }
  };

  const handleSearch = async () => {
    try {
      const res = await axios.get(
        `http://localhost:8081/api/products/search?keyword=${keyword}`,
        { headers: { Authorization: `Bearer ${token}` } }
      );
      setProducts(res.data);
    } catch (err) {
      console.error(err);
      alert("Tìm kiếm thất bại!");
    }
  };

  return (
    <div className="container mt-4">
      <h2>Quản lý sản phẩm</h2>

      <div className="d-flex justify-content-between mb-3">
        <div className="input-group w-50">
          <input
            type="text"
            className="form-control"
            placeholder="Tìm sản phẩm..."
            value={keyword}
            onChange={(e) => setKeyword(e.target.value)}
          />
          <button className="btn btn-primary" onClick={handleSearch}>
            Tìm
          </button>
        </div>
        <button className="btn btn-success" onClick={() => handleShowModal()}>
          Thêm sản phẩm
        </button>
      </div>

      <Table striped bordered hover>
        <thead>
          <tr>
            <th>STT</th>
            <th>ID</th>
            <th>Ảnh</th>
            <th>Tên</th>
            <th>Giá</th>
            <th>Discount</th>
            <th>Giá sau giảm</th>
            <th>Số lượng</th>
            <th>Danh mục</th>
            <th>Mô tả</th>
            <th>Hành động</th>
          </tr>
        </thead>
        <tbody>
          {products.map((p, idx) => (
            <tr key={p.id}>
              <td>{idx + 1}</td>
              <td>{p.id}</td>
              <td>
                {p.imageUrl ? (
                  <Image src={p.imageUrl} thumbnail width={80} />
                ) : (
                  "Chưa có"
                )}
              </td>
              <td>{p.name}</td>
              <td>{p.price}</td>
              <td>{p.discount}</td>
              <td>{p.finalPrice}</td>
              <td>{p.quantity}</td>
              <td>{p.categoryName || "Không có"}</td>
              <td>{p.description}</td>
              <td>
                <button
                  className="btn btn-warning btn-sm me-2"
                  onClick={() => handleShowModal(p)}
                >
                  Sửa
                </button>
                <button
                  className="btn btn-danger btn-sm"
                  onClick={() => handleDelete(p.id)}
                >
                  Xóa
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>

      {/* Modal */}
      <Modal show={showModal} onHide={handleCloseModal}>
        <Form onSubmit={handleSubmit}>
          <Modal.Header closeButton>
            <Modal.Title>
              {editProduct ? "Sửa sản phẩm" : "Thêm sản phẩm"}
            </Modal.Title>
          </Modal.Header>
          <Modal.Body>
            <Form.Group className="mb-3">
              <Form.Label>Tên sản phẩm</Form.Label>
              <Form.Control
                type="text"
                name="name"
                defaultValue={editProduct?.name || ""}
                required
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Mô tả</Form.Label>
              <Form.Control
                type="text"
                name="description"
                defaultValue={editProduct?.description || ""}
                required
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Giá</Form.Label>
              <Form.Control
                type="number"
                name="price"
                step="0.01"
                defaultValue={editProduct?.price || ""}
                required
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Discount</Form.Label>
              <Form.Control
                type="number"
                name="discount"
                step="0.01"
                defaultValue={editProduct?.discount || 0}
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Số lượng</Form.Label>
              <Form.Control
                type="number"
                name="quantity"
                defaultValue={editProduct?.quantity || ""}
                required
              />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Danh mục</Form.Label>
              <Form.Select
                name="categoryId"
                defaultValue={editProduct?.categoryId || ""}
                required
              >
                <option value="">-- Chọn danh mục --</option>
                {categories.map((c) => (
                  <option key={c.id} value={c.id}>
                    {c.name}
                  </option>
                ))}
              </Form.Select>
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Ảnh sản phẩm</Form.Label>
              <Form.Control type="file" name="imageFile" accept="image/*" />
              {editProduct?.imageUrl && (
                <div className="mt-2">
                  <Image src={editProduct.imageUrl} thumbnail width={100} />
                </div>
              )}
            </Form.Group>
          </Modal.Body>

          <Modal.Footer>
            <Button variant="secondary" onClick={handleCloseModal}>
              Hủy
            </Button>
            <Button type="submit" variant="primary">
              Lưu
            </Button>
          </Modal.Footer>
        </Form>
      </Modal>
    </div>
  );
}
