package com.example.NguyenHuynhThuHien_java.mapper;

import java.util.stream.Collectors;

import com.example.NguyenHuynhThuHien_java.dto.CartDto;
import com.example.NguyenHuynhThuHien_java.dto.CartItemDto;
import com.example.NguyenHuynhThuHien_java.entity.Cart;
import com.example.NguyenHuynhThuHien_java.entity.CartItem;

public class CartMapper {

    public static CartDto toDto(Cart cart) {
        if (cart == null) return null;

        return CartDto.builder()
                .id(cart.getId())
                .userId(cart.getUser().getId())
                .items(cart.getItems().stream()
                        .map(CartMapper::toItemDto)
                        .collect(Collectors.toList()))
                .createdAt(cart.getCreatedAt())
                .updatedAt(cart.getUpdatedAt())
                .build();
    }

    public static CartItemDto toItemDto(CartItem item) {
        return CartItemDto.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .quantity(item.getQuantity())
                .build();
    }
}
