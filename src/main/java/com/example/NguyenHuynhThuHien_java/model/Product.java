// package com.example.NguyenHuynhThuHien_java.model;

// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import jakarta.persistence.*;

// @Entity
// @Table(name = "products")

// // Lombok tự sinh getter, setter, toString, equals, hashCode
// @Data
// @NoArgsConstructor      // Tạo constructor rỗng
// @AllArgsConstructor     // Tạo constructor đầy đủ tham số
// // Lớp Product đại diện cho dữ liệu sản phẩm (Model trong MVC)
// @Builder

// public class Product {

// // Thuộc tính của sản phẩm
//     // private int id;
//     // private String name;
//     // private String description;
//     // private double price;
//     // private int quantity;
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;

//     @Column(nullable = false)
//     private String name;
//     @Column(length = 1000)
//     private String description;

//     private Double price;

//     private Integer quantity;
// }
