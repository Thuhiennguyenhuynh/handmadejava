package com.example.NguyenHuynhThuHien_java.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.NguyenHuynhThuHien_java.dto.OrderDto;
import com.example.NguyenHuynhThuHien_java.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Tạo order từ cart
    @PostMapping("/checkout/{userId}")
    public ResponseEntity<OrderDto> checkout(@PathVariable Long userId) {
        OrderDto order = orderService.createOrder(userId);
        return ResponseEntity.ok(order);
    }

    // Lấy tất cả order của user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderDto>> getOrdersByUser(@PathVariable Long userId) {
        List<OrderDto> orders = orderService.getOrdersByUser(userId);
        return ResponseEntity.ok(orders);
    }

    // Lấy chi tiết order
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDto> getOrderById(@PathVariable Long orderId) {
        OrderDto order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(order);
    }



    // Lấy tất cả đơn hàng (cho admin)
@GetMapping("/all")
public ResponseEntity<List<OrderDto>> getAllOrders() {
    return ResponseEntity.ok(orderService.getAllOrders());
}

// Cập nhật trạng thái đơn hàng
@PutMapping("/{orderId}/status")
public ResponseEntity<OrderDto> updateOrderStatus(
        @PathVariable Long orderId,
        @RequestParam String status) {
    return ResponseEntity.ok(orderService.updateOrderStatus(orderId, status));
}

}
