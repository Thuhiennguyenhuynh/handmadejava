package com.example.NguyenHuynhThuHien_java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.NguyenHuynhThuHien_java.entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
