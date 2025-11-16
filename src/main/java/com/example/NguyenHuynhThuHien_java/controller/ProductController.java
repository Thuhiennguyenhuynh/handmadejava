package com.example.NguyenHuynhThuHien_java.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
import com.example.NguyenHuynhThuHien_java.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductDto> getAllProducts() {
        return service.getAllProducts();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ProductDto addProduct(@ModelAttribute ProductDto productDto,
                                 @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        return service.addProduct(productDto, imageFile);
    }

    @GetMapping("/{id}")
    public ProductDto getProduct(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ProductDto updateProduct(@PathVariable Long id, @ModelAttribute ProductDto productDto,
                                    @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        return service.updateProduct(id, productDto, imageFile);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Sản phẩm đã bị xóa!";
    }

    @GetMapping("/search")
    public List<ProductDto> searchProducts(@RequestParam String keyword) {
         if (keyword == null || keyword.isBlank()) {
        return List.of(); // trả về rỗng thay vì lỗi 500
    }
        return service.searchByName(keyword);
    }

    // get by category (list)
    @GetMapping("/category/{categoryId}")
    public List<ProductDto> getByCategory(@PathVariable Long categoryId) {
        return service.getProductsByCategory(categoryId);
    }

    // paged by category
    @GetMapping("/category/{categoryId}/paged")
    public Page<ProductDto> getByCategoryPaged(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size
    ) {
        return service.getProductsByCategoryPaged(categoryId, page, size);
    }

    @GetMapping("/latest")
    public List<ProductDto> getLatestProducts() {
        return service.getLatestProducts();
    }

    @GetMapping("/discount")
    public List<ProductDto> getDiscountProducts() {
        return service.getDiscountProducts();
    }

    // related
    @GetMapping("/{id}/related")
    public List<ProductDto> getRelated(@PathVariable Long id) {
        return service.getRelatedProducts(id);
    }
}
