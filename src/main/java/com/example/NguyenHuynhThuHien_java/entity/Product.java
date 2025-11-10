// package com.example.NguyenHuynhThuHien_java.entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;
// public class Product {
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
//     private String name;
//     private Double price;
//     private String description;
//     private String quantity;
//     @ManyToOne
//     @JoinColumn(name = "category_id")
//     private Category category;
// }










// package com.example.NguyenHuynhThuHien_java.entity;

// import java.time.LocalDateTime;

// import org.hibernate.annotations.CreationTimestamp;
// import org.hibernate.annotations.UpdateTimestamp;

// import jakarta.persistence.Column;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.Table;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// @Entity
// @Table(name = "products")
// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// public class Product {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private Double discount;

//     public Double getDiscount() {
//         return discount;
//     }

//     @Column(name = "created_date")
//     private LocalDateTime createdDate = LocalDateTime.now();

//     private String name;
//     private String imageUrl;
    
//     private Double price;
//     private String description;
//     private String quantity;

//     @ManyToOne
//     @JoinColumn(name = "category_id")
//     private Category category;



//      @CreationTimestamp
//     @Column(updatable = false)
//     private LocalDateTime createdAt;   // Ngày thêm sản phẩm

//     @UpdateTimestamp
//     private LocalDateTime updatedAt;   // Ngày sửa sản phẩm
// }





package com.example.NguyenHuynhThuHien_java.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products", uniqueConstraints = {
        @UniqueConstraint(columnNames = "name") // tên sản phẩm không trùng
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 500)
    private String description;

    @NotNull
    @Positive
    private Double price;

    @NotBlank
    @Pattern(regexp = "\\d+")
    private String quantity;

    private Double discount;

    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @NotNull(message = "Danh mục sản phẩm không được để trống")
    private Category category;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
