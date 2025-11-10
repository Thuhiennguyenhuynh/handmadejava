package com.example.NguyenHuynhThuHien_java.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NguyenHuynhThuHien_java.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String keyword);

    List<Product> findByCategoryId(Long categoryId);

    // List<Product> findTop10ByOrderByCreatedDateDesc();

    List<Product> findTop10ByOrderByCreatedAtDesc();

}

// package com.example.NguyenHuynhThuHien_java.repository;
// //import thư viện
// import java.util.ArrayList;
// import java.util.List;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// // Repository: Quản lý dữ liệu sản phẩm
// public class ProductRepository {
//     // List lưu trữ sản phẩm
//     private List<Product> products = new ArrayList<>();
//     // Tạo phương thức Lấy toàn bộ danh sách sản phẩm
//     public List<Product> getAllProducts() {
//         return products;
//     }
//     // Tạo phương thức Lưu một sản phẩm mới vào danh sách
//     public void addProduct(Product product) {
//         products.add(product);
//     }
//     //Sửa sản phẩm 
//     public void updateProduct(int id, Product product) {
//         products.set(id, product);
//     }
//     //xóa sản phẩm
//     public void deleteProduct(int id) {
//         products.remove(id);
//     }
//     }

