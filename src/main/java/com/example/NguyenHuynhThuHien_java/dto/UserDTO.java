package com.example.NguyenHuynhThuHien_java.dto;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor

public class UserDTO {

    private Long id;
    private String username;
    private String name;
    private String role;
    private String email;
    private String phone;
    private String address;
     private String password;
}
