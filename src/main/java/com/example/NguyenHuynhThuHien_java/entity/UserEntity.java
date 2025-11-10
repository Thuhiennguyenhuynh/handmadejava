package com.example.NguyenHuynhThuHien_java.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Builder
@Setter

public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String password;
    private String name;
    @Column(nullable = false)
    private String role;

    @Column(nullable = false, unique = true)
    private String email;

    private String address;
    private String phoneNumber;
}
// package com.example.NguyenHuynhThuHien_java.entity;

// import jakarta.persistence.*;
// import lombok.*;

// @Entity
// @Table(name = "users")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder(toBuilder = true) // ✅ Cho phép dùng builder mà không phá các constructor khác
// public class UserEntity {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(unique = true, nullable = false)
//     private String username;

//     @Column(nullable = false)
//     private String password;

//     // private String name;
//     // private String email;
//     // private String address;
//     // private String phoneNumber;
//     private String role;
// }
