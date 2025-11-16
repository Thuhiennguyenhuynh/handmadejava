package com.example.NguyenHuynhThuHien_java.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.NguyenHuynhThuHien_java.dto.OrderDto;
import com.example.NguyenHuynhThuHien_java.dto.OrderItemDto;
import com.example.NguyenHuynhThuHien_java.entity.Cart;
import com.example.NguyenHuynhThuHien_java.entity.CartItem;
import com.example.NguyenHuynhThuHien_java.entity.Order;
import com.example.NguyenHuynhThuHien_java.entity.OrderItem;
import com.example.NguyenHuynhThuHien_java.entity.User;
import com.example.NguyenHuynhThuHien_java.mapper.OrderMapper;
import com.example.NguyenHuynhThuHien_java.repository.CartRepository;
import com.example.NguyenHuynhThuHien_java.repository.OrderRepository;
import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
import com.example.NguyenHuynhThuHien_java.service.OrderService;
    

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    @Override
    public OrderDto createOrder(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null || cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty for user id: " + userId);
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double totalPrice = 0;

        for (CartItem cartItem : cart.getItems()) {
            double price = cartItem.getProduct().getPrice();
            int quantity = cartItem.getQuantity();
            totalPrice += price * quantity;

            OrderItem orderItem = OrderItem.builder()
                    .product(cartItem.getProduct())
                    .quantity(quantity)
                    .price(price)
                    .build();
            orderItems.add(orderItem);
        }

        Order order = Order.builder()
                .user(user)
                .status("PENDING")
                .totalPrice(totalPrice)
                .items(orderItems)
                .build();

        // liên kết orderItem -> order
        orderItems.forEach(item -> item.setOrder(order));

        Order saved = orderRepository.save(order);

        // clear cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return OrderMapper.toDto(saved);
    }

    @Override
    public List<OrderDto> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(OrderMapper::toDto)
                .toList();
    }

    @Override
    public OrderDto getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));
        return OrderMapper.toDto(order);
    }


    @Override
public List<OrderDto> getAllOrders() {
    return orderRepository.findAll()
            .stream()
            .map(OrderMapper::toDto)
            .toList();
}

@Override
public OrderDto updateOrderStatus(Long orderId, String status) {
    Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
    order.setStatus(status);
    Order updated = orderRepository.save(order);
    return OrderMapper.toDto(updated);
}

}
