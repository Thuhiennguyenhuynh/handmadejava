// package com.example.NguyenHuynhThuHien_java.mapper;

// import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// public class ProductMapper {
//     public static ProductDto toDto(Product p) {
//         if (p == null) return null;
//         return ProductDto.builder()
//                 .id(p.getId())
//                 .name(p.getName())
//                 .description(p.getDescription())
//                 .price(p.getPrice())
//                 .quantity(p.getQuantity())
//                 .build();
//     }

//     public static Product toEntity(ProductDto d) {
//         if (d == null) return null;
//         return Product.builder()
//                 .id(d.getId())
//                 .name(d.getName())
//                 .description(d.getDescription())
//                 .price(d.getPrice())
//                 .quantity(d.getQuantity())
//                 .build();
//     }
// }






// package com.example.NguyenHuynhThuHien_java.mapper;

// import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
// import com.example.NguyenHuynhThuHien_java.entity.Category;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// import com.example.NguyenHuynhThuHien_java.repository.CategoryRepository;

// public class ProductMapper {

//     // Chuyển từ Product -> ProductDto
//     public static ProductDto toDto(Product p) {
//         if (p == null) return null;
//         return ProductDto.builder()
//                 .id(p.getId())
//                 .name(p.getName())
//                 .description(p.getDescription())
//                 .price(p.getPrice())
//                 .quantity(p.getQuantity())
//                 .categoryId(p.getCategory() != null ? p.getCategory().getId() : null) // ánh xạ categoryId
//                 .imageUrl(p.getImageUrl())
//                 .build();
//     }

//     // Chuyển từ ProductDto -> Product (cần categoryRepository để lấy category)
//     public static Product toEntity(ProductDto d, CategoryRepository categoryRepository) {
//         if (d == null) return null;

//         Product product = Product.builder()
//                 .id(d.getId())
//                 .name(d.getName())
//                 .description(d.getDescription())
//                 .price(d.getPrice())
//                 .quantity(d.getQuantity())
//                 .imageUrl(d.getImageUrl())
//                 .build();

//         if (d.getCategoryId() != null) {
//             Category category = categoryRepository.findById(d.getCategoryId())
//                     .orElseThrow(() -> new RuntimeException("Category not found with id: " + d.getCategoryId()));
//             product.setCategory(category);
//         }


        
//         return product;
//     }
// }



// package com.example.NguyenHuynhThuHien_java.mapper;

// import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// public class ProductMapper {
//     public static ProductDto toDto(Product p) {
//         if (p == null) return null;
//         return ProductDto.builder()
//                 .id(p.getId())
//                 .name(p.getName())
//                 .description(p.getDescription())
//                 .price(p.getPrice())
//                 .quantity(p.getQuantity())
//                 .build();
//     }

//     public static Product toEntity(ProductDto d) {
//         if (d == null) return null;
//         return Product.builder()
//                 .id(d.getId())
//                 .name(d.getName())
//                 .description(d.getDescription())
//                 .price(d.getPrice())
//                 .quantity(d.getQuantity())
//                 .build();
//     }
// }



// package com.example.NguyenHuynhThuHien_java.mapper;

// import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
// import com.example.NguyenHuynhThuHien_java.entity.Category;
// import com.example.NguyenHuynhThuHien_java.entity.Product;
// import com.example.NguyenHuynhThuHien_java.repository.CategoryRepository;

// public class ProductMapper {

//     // Chuyển từ Product -> ProductDto
//     public static ProductDto toDto(Product p) {
//         if (p == null) return null;
//         return ProductDto.builder()
//                 .id(p.getId())
//                 .name(p.getName())
//                 .description(p.getDescription())
//                 .price(p.getPrice())
//                 .quantity(p.getQuantity())
//                 .categoryId(p.getCategory() != null ? p.getCategory().getId() : null) // ánh xạ categoryId
//                 .imageUrl(p.getImageUrl())
//                 .build();
//     }

//     // Chuyển từ ProductDto -> Product (cần categoryRepository để lấy category)
//     public static Product toEntity(ProductDto d, CategoryRepository categoryRepository) {
//         if (d == null) return null;

//         Product product = Product.builder()
//                 .id(d.getId())
//                 .name(d.getName())
//                 .description(d.getDescription())
//                 .price(d.getPrice())
//                 .quantity(d.getQuantity())
//                 .imageUrl(d.getImageUrl())
//                 .build();

//         if (d.getCategoryId() != null) {
//             Category category = categoryRepository.findById(d.getCategoryId())
//                     .orElseThrow(() -> new RuntimeException("Category not found with id: " + d.getCategoryId()));
//             product.setCategory(category);
//         }


        
//         return product;
//     }
// }




package com.example.NguyenHuynhThuHien_java.mapper;

import com.example.NguyenHuynhThuHien_java.dto.ProductDto;
import com.example.NguyenHuynhThuHien_java.entity.Category;
import com.example.NguyenHuynhThuHien_java.entity.Product;
import com.example.NguyenHuynhThuHien_java.repository.CategoryRepository;

public class ProductMapper {

public static Product toEntity(ProductDto dto, CategoryRepository categoryRepository) {
    Product product = new Product();

    product.setId(dto.getId());
    product.setName(dto.getName());
    product.setDescription(dto.getDescription());
    product.setPrice(dto.getPrice());
    product.setQuantity(dto.getQuantity());
    product.setImageUrl(dto.getImageUrl());

    // ✅ Nếu null thì set = 0
    product.setDiscount(dto.getDiscount() != null ? dto.getDiscount() : 0.0);

    if (dto.getCategoryId() != null) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found: " + dto.getCategoryId()));
        product.setCategory(category);
    }

    return product;
}

 public static ProductDto toDto(Product entity) {
    ProductDto dto = new ProductDto();

    dto.setId(entity.getId());
    dto.setName(entity.getName());
    dto.setDescription(entity.getDescription());
    dto.setPrice(entity.getPrice());
    dto.setQuantity(entity.getQuantity());
    dto.setImageUrl(entity.getImageUrl());
    dto.setDiscount(entity.getDiscount());

    // ✅ Tính giá sau giảm
    if (entity.getDiscount() != null && entity.getDiscount() > 0) {
        dto.setFinalPrice(entity.getPrice() - entity.getPrice() * entity.getDiscount() / 100);
    } else {
        dto.setFinalPrice(entity.getPrice());
    }

    if (entity.getCategory() != null) {
        dto.setCategoryId(entity.getCategory().getId());
        dto.setCategoryName(entity.getCategory().getName());
    }

    return dto;
}

}
