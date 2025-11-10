package com.example.NguyenHuynhThuHien_java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.NguyenHuynhThuHien_java.entity.Cart;
import com.example.NguyenHuynhThuHien_java.entity.Order;
import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUserId(Long userId);
}