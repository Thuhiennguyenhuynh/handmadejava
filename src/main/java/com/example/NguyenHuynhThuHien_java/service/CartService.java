package com.example.NguyenHuynhThuHien_java.service;

import com.example.NguyenHuynhThuHien_java.dto.CartDto;
import java.util.List;

public interface CartService {
    CartDto getCartByUser(Long userId);
    CartDto addToCart(Long userId, Long productId, int quantity);
    CartDto removeFromCart(Long userId, Long productId);
    void clearCart(Long userId);
    List<CartDto> getAllCarts();

}
