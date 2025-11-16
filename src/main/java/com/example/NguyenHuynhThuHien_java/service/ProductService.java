package com.example.NguyenHuynhThuHien_java.service;

import java.util.List;

import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface ProductService {
    List<ProductDto> getAllProducts();
    ProductDto getProductById(Long id);
    ProductDto addProduct(ProductDto productDto, MultipartFile imageFile) throws IOException;
    ProductDto updateProduct(Long id, ProductDto productDto, MultipartFile imageFile) throws IOException;
    void deleteProduct(Long id);
    List<ProductDto> searchByName(String keyword);
    List<ProductDto> getProductsByCategory(Long categoryId);
    Page<ProductDto> getProductsByCategoryPaged(Long categoryId, int page, int size);
    List<ProductDto> getLatestProducts();
    List<ProductDto> getDiscountProducts();
    List<ProductDto> getRelatedProducts(Long productId);
}
