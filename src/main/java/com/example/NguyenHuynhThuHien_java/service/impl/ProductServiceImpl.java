package com.example.NguyenHuynhThuHien_java.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
import com.example.NguyenHuynhThuHien_java.entity.Product;
import com.example.NguyenHuynhThuHien_java.exception.ResourceNotFoundException;
import com.example.NguyenHuynhThuHien_java.mapper.ProductMapper;
import com.example.NguyenHuynhThuHien_java.repository.CategoryRepository;
import com.example.NguyenHuynhThuHien_java.repository.ProductRepository;
import com.example.NguyenHuynhThuHien_java.service.ProductService;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Autowired
    private Cloudinary cloudinary;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    private String uploadToCloudinary(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;
        var uploaded = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("folder", "products"));
        return uploaded.get("secure_url").toString();
    }

    private Double calculateFinalPrice(Product p) {
        if (p.getDiscount() == null || p.getDiscount() <= 0) return p.getPrice();
        return p.getPrice() - p.getPrice() * p.getDiscount() / 100.0;
    }

    @Override
    public ProductDto addProduct(ProductDto productDto, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            productDto.setImageUrl(uploadToCloudinary(imageFile));
        }
        Product product = ProductMapper.toEntity(productDto, categoryRepository);
        if (product.getDiscount() == null) product.setDiscount(0.0);
        Product saved = productRepository.save(product);
        ProductDto dto = ProductMapper.toDto(saved);
        dto.setFinalPrice(calculateFinalPrice(saved));
        return dto;
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto, MultipartFile imageFile) throws IOException {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        existing.setName(productDto.getName());
        existing.setDescription(productDto.getDescription());
        existing.setPrice(productDto.getPrice());
        existing.setQuantity(productDto.getQuantity());
        existing.setDiscount(productDto.getDiscount() != null ? productDto.getDiscount() : 0.0);

        if (productDto.getCategoryId() != null) {
            existing.setCategory(categoryRepository.findById(productDto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + productDto.getCategoryId())));
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            existing.setImageUrl(uploadToCloudinary(imageFile));
        }

        Product saved = productRepository.save(existing);
        ProductDto dto = ProductMapper.toDto(saved);
        dto.setFinalPrice(calculateFinalPrice(saved));
        if (saved.getCategory() != null) dto.setCategoryName(saved.getCategory().getName());
        return dto;
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        ProductDto dto = ProductMapper.toDto(product);
        dto.setFinalPrice(calculateFinalPrice(product));
        if (product.getCategory() != null) dto.setCategoryName(product.getCategory().getName());
        return dto;
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(p -> {
                    ProductDto dto = ProductMapper.toDto(p);
                    dto.setFinalPrice(calculateFinalPrice(p));
                    if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // @Override
    // public List<ProductDto> searchByName(String keyword) {
    //     return productRepository.findByNameContainingIgnoreCase(keyword)
    //             .stream()
    //             .map(p -> {
    //                 ProductDto dto = ProductMapper.toDto(p);
    //                 dto.setFinalPrice(calculateFinalPrice(p));
                    
    //                 if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
    //                 return dto;
    //             })
    //             .collect(Collectors.toList());
    // }



    @Override
public List<ProductDto> searchByName(String keyword) {
    if (keyword == null || keyword.isBlank()) {
        return List.of(); // tránh gọi repository với null
    }
    return productRepository.findByNameContainingIgnoreCase(keyword)
            .stream()
            .map(p -> {
                ProductDto dto = ProductMapper.toDto(p);
                dto.setFinalPrice(calculateFinalPrice(p));
                if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
                return dto;
            })
            .collect(Collectors.toList());
}


    @Override
    public List<ProductDto> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId)
                .stream()
                .map(p -> {
                    ProductDto dto = ProductMapper.toDto(p);
                    dto.setFinalPrice(calculateFinalPrice(p));
                    if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
                    return dto;
                }).collect(Collectors.toList());
    }

    @Override
    public Page<ProductDto> getProductsByCategoryPaged(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Product> pageResult = productRepository.findByCategoryId(categoryId, pageable);
        return pageResult.map(p -> {
            ProductDto dto = ProductMapper.toDto(p);
            dto.setFinalPrice(calculateFinalPrice(p));
            if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
            return dto;
        });
    }

    @Override
    public List<ProductDto> getLatestProducts() {
        return productRepository.findTop10ByOrderByCreatedAtDesc()
                .stream()
                .map(p -> {
                    ProductDto dto = ProductMapper.toDto(p);
                    dto.setFinalPrice(calculateFinalPrice(p));
                    if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getDiscountProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getDiscount() != null && p.getDiscount() > 0)
                .map(p -> {
                    ProductDto dto = ProductMapper.toDto(p);
                    dto.setFinalPrice(calculateFinalPrice(p));
                    if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getRelatedProducts(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
        Long catId = product.getCategory() != null ? product.getCategory().getId() : null;
        if (catId == null) return List.of();
        return productRepository.findTop10ByCategoryIdAndIdNot(catId, productId)
                .stream()
                .map(p -> {
                    ProductDto dto = ProductMapper.toDto(p);
                    dto.setFinalPrice(calculateFinalPrice(p));
                    if (p.getCategory() != null) dto.setCategoryName(p.getCategory().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
