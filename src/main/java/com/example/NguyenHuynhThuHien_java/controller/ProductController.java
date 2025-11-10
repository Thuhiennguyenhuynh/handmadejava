package com.example.NguyenHuynhThuHien_java.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
import com.example.NguyenHuynhThuHien_java.service.ProductService;
import java.io.IOException;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService service;

    // Dùng constructor injection (chuẩn hơn @Autowired field injection)
    public ProductController(ProductService service) {
        this.service = service;
    }

    // Lấy danh sách tất cả sản phẩm (GET)
    @GetMapping
    public List<ProductDto> getAllProducts() {
        return service.getAllProducts();
    }

    // Thêm một sản phẩm mới (POST)
    // @PostMapping
    // public ProductDto addProduct(@RequestBody ProductDto productDto) {
    //     return service.addProduct(productDto);
    // }
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ProductDto addProduct(
            @ModelAttribute ProductDto productDto,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile
    ) throws IOException {
        return service.addProduct(productDto, imageFile);
    }

    // Lấy 1 sản phẩm theo id (GET)
    @GetMapping("/{id}")
    public ProductDto getProduct(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // Sửa 1 sản phẩm (PUT)
    // @PutMapping("/{id}")
    // public ProductDto updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
    //     return service.updateProduct(id, productDto);
    // }
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ProductDto updateProduct(
            @PathVariable Long id,
            @ModelAttribute ProductDto productDto,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile
    ) throws IOException {
        return service.updateProduct(id, productDto, imageFile);
    }

    // Xóa 1 sản phẩm (DELETE)
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Sản phẩm đã bị xóa!";
    }

    // Tìm kiếm sản phẩm theo tên (GET)
    @GetMapping("/search")
    public List<ProductDto> searchProducts(@RequestParam String keyword) {
        return service.searchByName(keyword);
    }

    // ✅ Lấy sản phẩm theo danh mục
    @GetMapping("/category/{categoryId}")
    public List<ProductDto> getByCategory(@PathVariable Long categoryId) {
        return service.getProductsByCategory(categoryId);
    }

// ✅ Lấy sản phẩm mới nhất
    @GetMapping("/latest")
    public List<ProductDto> getLatestProducts() {
        return service.getLatestProducts();
    }

// ✅ Lấy sản phẩm khuyến mãi
    @GetMapping("/discount")
    public List<ProductDto> getDiscountProducts() {
        return service.getDiscountProducts();
    }

}

// package com.example.NguyenHuynhThuHien_java.controller;
// import java.util.List;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// import com.example.NguyenHuynhThuHien_java.service.ProductService;
// @RestController
// @RequestMapping("/api/products")
// // API chính
// public class ProductController {
//     private ProductService service = new ProductService();
//     // Lấy danh sách tất cả sản phẩm (GET)
//     @GetMapping
//     public List<Product> getAllProducts() {
//         return service.getAllProducts();
//     }
//     // Thêm một sản phẩm mới (POST)
//     @PostMapping
//     public String addProduct(@RequestBody Product product) {
//         service.addProduct(product);
//         return "Sản phẩm được thêm thành công!";
//     }
//     //Sửa 1 sản phẩm (PUT)
//     @PutMapping("/{id}")
//     public String updateProduct(@PathVariable int id, @RequestBody Product product) {
//         service.updateProduct(id, product);
//         return "Sản phẩm được cập nhật thành công!";
//     }
//     //Xóa 1 sản phẩm (DELETE)   
//     @DeleteMapping("/{id}")
//     public String deleteProduct(@PathVariable int id) {
//         service.deleteProduct(id);
//         return "Sản phẩm đã bị xóa!";
//     }

// }
