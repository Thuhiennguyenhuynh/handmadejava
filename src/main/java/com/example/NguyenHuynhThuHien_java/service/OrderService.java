package com.example.NguyenHuynhThuHien_java.service;

import com.example.NguyenHuynhThuHien_java.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(Long userId);
    List<OrderDto> getOrdersByUser(Long userId);
    OrderDto getOrderById(Long orderId);
    List<OrderDto> getAllOrders();
    OrderDto updateOrderStatus(Long orderId, String status);
}
