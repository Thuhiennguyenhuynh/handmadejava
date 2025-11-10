package com.example.NguyenHuynhThuHien_java.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {
    private Long id; 
    private Long productId;
    private String productName;
    private Double price;
    private int quantity;
    private String imageUrl;
}
