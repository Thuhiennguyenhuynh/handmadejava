package com.example.NguyenHuynhThuHien_java.service;

import java.util.List;

import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface ProductService {

    // ProductDto addProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Long id);

    ProductDto addProduct(ProductDto productDto, MultipartFile imageFile) throws IOException;
    ProductDto updateProduct(Long id, ProductDto productDto, MultipartFile imageFile) throws IOException;

    // ProductDto updateProduct(Long id, ProductDto productDto);

    void deleteProduct(Long id);

    List<ProductDto> searchByName(String keyword);

    List<ProductDto> getProductsByCategory(Long categoryId);

    List<ProductDto> getLatestProducts();

    List<ProductDto> getDiscountProducts();

}

// Service: Xử lý logic nghiệp vụ sản phẩm
// public class ProductService {
// // Gọi Repository để lưu trữ và lấy dữ liệu
//     private ProductRepository repository = new ProductRepository();
//    // Tạo phương thức Lấy toàn bộ danh sách sản phẩm
//     public java.util.List<com.example.NguyenHuynhThuHien_java.entity.Product> getAllProducts() {
//          return repository.getAllProducts();
//     }
//     // Tạo phương thức thêm sản phẩm mới
//     public void addProduct(com.example.NguyenHuynhThuHien_java.entity.Product product) {
//         repository.addProduct(product);
//     }
//     // Tạo phương thức cập nhật sản phẩm
//     public void updateProduct(int id, com.example.NguyenHuynhThuHien_java.entity.Product product) {
//         repository.updateProduct(id, product);
//     }   
// // Tạo phương thức xóa sản phẩm
//     public void deleteProduct(int id) {
//         repository.deleteProduct(id);
//     }
    
// }
