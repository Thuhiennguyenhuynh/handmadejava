package com.example.NguyenHuynhThuHien_java.mapper;

import com.example.NguyenHuynhThuHien_java.dto.RegisterRequest;
import com.example.NguyenHuynhThuHien_java.entity.User;


public class UserMapper {
    public static User toEntity(RegisterRequest dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setAddress(dto.getAddress());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole("USER");
        return user;
    }

}
