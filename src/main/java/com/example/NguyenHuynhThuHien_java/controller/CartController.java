package com.example.NguyenHuynhThuHien_java.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.NguyenHuynhThuHien_java.dto.CartDto;
import com.example.NguyenHuynhThuHien_java.service.CartService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // Lấy cart của user
    @GetMapping("/{userId}")
    public ResponseEntity<CartDto> getCart(@PathVariable Long userId) {
        CartDto cart = cartService.getCartByUser(userId);
        return ResponseEntity.ok(cart);
    }

    // Thêm sản phẩm vào cart
    @PostMapping("/{userId}/add")
    public ResponseEntity<CartDto> addToCart(
            @PathVariable Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity) {
        CartDto updatedCart = cartService.addToCart(userId, productId, quantity);
        return ResponseEntity.ok(updatedCart);
    }

    // Xóa sản phẩm khỏi cart
    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<CartDto> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {
        CartDto updatedCart = cartService.removeFromCart(userId, productId);
        return ResponseEntity.ok(updatedCart);
    }

    // Clear cart
    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }


       // Lấy tất cả cart (dùng cho admin)
    @GetMapping("/all")
    public ResponseEntity<List<CartDto>> getAllCarts() {
        List<CartDto> carts = cartService.getAllCarts();
        return ResponseEntity.ok(carts);
    }
}
