package com.example.NguyenHuynhThuHien_java.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;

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

    // Upload ảnh lên Cloudinary
    private String uploadToCloudinary(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;

        var uploaded = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap("folder", "products")
        );

        return uploaded.get("secure_url").toString();
    }

    @Override
    public ProductDto addProduct(ProductDto productDto, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            productDto.setImageUrl(uploadToCloudinary(imageFile));
        }

        Product product = ProductMapper.toEntity(productDto, categoryRepository);
        Product saved = productRepository.save(product);
        return ProductMapper.toDto(saved);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto, MultipartFile imageFile) throws IOException {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        existing.setName(productDto.getName());
        existing.setDescription(productDto.getDescription());
        existing.setPrice(productDto.getPrice());
        existing.setQuantity(productDto.getQuantity());

        if (productDto.getCategoryId() != null) {
            existing.setCategory(categoryRepository.findById(productDto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Category not found with id: " + productDto.getCategoryId()
                    )));
        } else {
            existing.setCategory(null);
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            existing.setImageUrl(uploadToCloudinary(imageFile));
        }

        return ProductMapper.toDto(productRepository.save(existing));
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
        return ProductMapper.toDto(product);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> searchByName(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId)
                .stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getLatestProducts() {
        return productRepository.findTop10ByOrderByCreatedAtDesc()
                .stream()
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> getDiscountProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getDiscount() != null && p.getDiscount() > 0)
                .map(ProductMapper::toDto)
                .collect(Collectors.toList());
    }
}






// package com.example.NguyenHuynhThuHien_java.service.impl;

// import java.nio.file.Files;
// import java.nio.file.Paths;
// import java.nio.file.StandardCopyOption;
// import java.util.List;
// import java.util.stream.Collectors;

// import org.springframework.stereotype.Service;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.transaction.annotation.Transactional;
// import org.springframework.web.multipart.MultipartFile;

// import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// import com.example.NguyenHuynhThuHien_java.exception.ResourceNotFoundException;
// import com.example.NguyenHuynhThuHien_java.mapper.ProductMapper;
// import com.example.NguyenHuynhThuHien_java.repository.CategoryRepository;
// import com.example.NguyenHuynhThuHien_java.repository.ProductRepository;
// import com.example.NguyenHuynhThuHien_java.service.ProductService;
// import java.io.IOException;
// import java.nio.file.Path;




// @Service
// @Transactional
// public class ProductServiceImpl implements ProductService {

//     private final ProductRepository productRepository;
//     private final CategoryRepository categoryRepository;
//     @Value("${uploads.path:uploads}")
//     private String uploadDir;

//     public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
//         this.productRepository = productRepository;
//         this.categoryRepository = categoryRepository;
//     }
//     private String saveImage(MultipartFile file) throws IOException {
//         if (file == null || file.isEmpty()) return null;
//         Path dir = Paths.get(uploadDir).toAbsolutePath().normalize();
//         if (!Files.exists(dir)) Files.createDirectories(dir);

//         String original = file.getOriginalFilename() != null ? file.getOriginalFilename() : "file";
//         String safeName = original.replaceAll("[^a-zA-Z0-9._-]", "_");
//         String filename = System.currentTimeMillis() + "_" + safeName;
//         Path path = dir.resolve(filename);
//         Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
//         return "/images/" + filename;
//     }
//     // @Override
//     // public ProductDto addProduct(ProductDto productDto) {
//     //     Product product = ProductMapper.toEntity(productDto);
//     //     if (productDto.getCategoryId() != null) {
//     //         product.setCategory(categoryRepository.findById(productDto.getCategoryId())
//     //             .orElseThrow(() -> new ResourceNotFoundException(
//     //                 "Category not found with id: " + productDto.getCategoryId()
//     //             )));
//     //     }
//     //     return ProductMapper.toDto(productRepository.save(product));
//     // }

// // public ProductDto addProduct(ProductDto productDto) {
// //     Product product = ProductMapper.toEntity(productDto, categoryRepository); // <--- sửa ở đây
// //     Product saved = productRepository.save(product);
// //     return ProductMapper.toDto(saved);
// // }

// //     @Override
// //     public ProductDto updateProduct(Long id, ProductDto productDto) {
// //         Product existing = productRepository.findById(id)
// //             .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

// //         existing.setName(productDto.getName());
// //         existing.setDescription(productDto.getDescription());
// //         existing.setPrice(productDto.getPrice());
// //         existing.setQuantity(productDto.getQuantity());

// //         if (productDto.getCategoryId() != null) {
// //             existing.setCategory(categoryRepository.findById(productDto.getCategoryId())
// //                 .orElseThrow(() -> new ResourceNotFoundException(
// //                     "Category not found with id: " + productDto.getCategoryId()
// //                 )));
// //         } else {
// //             existing.setCategory(null);
// //         }

// //         return ProductMapper.toDto(productRepository.save(existing));
// //     }



// @Override
// public ProductDto addProduct(ProductDto productDto, MultipartFile imageFile) throws IOException {
//     if (imageFile != null && !imageFile.isEmpty()) {
//         productDto.setImageUrl(saveImage(imageFile));
//     }
//     Product product = ProductMapper.toEntity(productDto, categoryRepository);
//     Product saved = productRepository.save(product);
//     return ProductMapper.toDto(saved);
// }

// @Override
// public ProductDto updateProduct(Long id, ProductDto productDto, MultipartFile imageFile) throws IOException {
//     Product existing = productRepository.findById(id)
//         .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

//     existing.setName(productDto.getName());
//     existing.setDescription(productDto.getDescription());
//     existing.setPrice(productDto.getPrice());
//     existing.setQuantity(productDto.getQuantity());

//     if (productDto.getCategoryId() != null) {
//         existing.setCategory(categoryRepository.findById(productDto.getCategoryId())
//             .orElseThrow(() -> new ResourceNotFoundException(
//                 "Category not found with id: " + productDto.getCategoryId()
//             )));
//     } else {
//         existing.setCategory(null);
//     }

//     if (imageFile != null && !imageFile.isEmpty()) {
//         existing.setImageUrl(saveImage(imageFile));
//     }

//     return ProductMapper.toDto(productRepository.save(existing));
// }

//     @Override
//     public List<ProductDto> searchByName(String keyword) {
//         return productRepository.findByNameContainingIgnoreCase(keyword)
//                 .stream()
//                 .map(ProductMapper::toDto)
//                 .collect(Collectors.toList());
//     }

//     @Override
//     public void deleteProduct(Long id) {
//         if (!productRepository.existsById(id)) {
//             throw new ResourceNotFoundException("Product not found with id: " + id);
//         }
//         productRepository.deleteById(id);
//     }
//     @Override
//     public ProductDto getProductById(Long id) {
//         Product product = productRepository.findById(id)
//             .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
//         return ProductMapper.toDto(product);
//     }
// @Override
// public List<ProductDto> getAllProducts() {
//     return productRepository.findAll()
//             .stream()
//             .map(p -> ProductMapper.toDto(p))
//             .collect(Collectors.toList());
// }

// @Override
// public List<ProductDto> getProductsByCategory(Long categoryId) {
//     return productRepository.findByCategoryId(categoryId)
//             .stream()
//             .map(ProductMapper::toDto)
//             .collect(Collectors.toList());
// }

// @Override
// public List<ProductDto> getLatestProducts() {
//     return productRepository.findTop10ByOrderByCreatedDateDesc()
//             .stream()
//             .map(ProductMapper::toDto)
//             .collect(Collectors.toList());
// }

// @Override
// public List<ProductDto> getDiscountProducts() {
//     return productRepository.findAll()
//             .stream()
//             .filter(p -> p.getDiscount() != null && p.getDiscount() > 0) // giả sử có field discount
//             .map(ProductMapper::toDto)
//             .collect(Collectors.toList());
// }


// }
