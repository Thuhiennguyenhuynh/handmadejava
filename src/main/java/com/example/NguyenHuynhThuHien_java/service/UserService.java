package com.example.NguyenHuynhThuHien_java.service;

import com.example.NguyenHuynhThuHien_java.dto.LoginRequest;
import com.example.NguyenHuynhThuHien_java.dto.RegisterRequest;
import com.example.NguyenHuynhThuHien_java.dto.UserDTO;

import java.util.List;

public interface UserService {

    String register(RegisterRequest request);

    String login(LoginRequest request);

    List<UserDTO> getAllUsers();

    void deleteUser(Long id);

    UserDTO updateUser(Long id, UserDTO dto);

    UserDTO getByUsername(String username);

}
