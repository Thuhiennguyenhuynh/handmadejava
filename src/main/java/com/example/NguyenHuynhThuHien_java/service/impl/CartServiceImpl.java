    package com.example.NguyenHuynhThuHien_java.service.impl;

    import java.util.ArrayList;
    import java.util.stream.Collectors;

    import org.springframework.stereotype.Service;
    import org.springframework.transaction.annotation.Transactional;

    import com.example.NguyenHuynhThuHien_java.dto.CartDto;
    import com.example.NguyenHuynhThuHien_java.entity.Cart;
    import com.example.NguyenHuynhThuHien_java.entity.CartItem;
    import com.example.NguyenHuynhThuHien_java.entity.Product;
    import com.example.NguyenHuynhThuHien_java.entity.User;
    import com.example.NguyenHuynhThuHien_java.mapper.CartMapper;
    import com.example.NguyenHuynhThuHien_java.repository.CartRepository;
    import com.example.NguyenHuynhThuHien_java.repository.ProductRepository;
    import com.example.NguyenHuynhThuHien_java.repository.UserRepository;
    import com.example.NguyenHuynhThuHien_java.service.CartService;
    import java.util.List;

    import lombok.RequiredArgsConstructor;

    @Service
    @Transactional
    @RequiredArgsConstructor
    public class CartServiceImpl implements CartService {

        private final CartRepository cartRepository;
        private final ProductRepository productRepository;
        private final UserRepository userRepository;

        @Override
        public CartDto getCartByUser(Long userId) {
            Cart cart = cartRepository.findByUserId(userId);
            if (cart == null) return null;
            if (cart.getItems() == null) cart.setItems(new ArrayList<>());
            return CartMapper.toDto(cart);
        }

        @Override
        public CartDto addToCart(Long userId, Long productId, int quantity) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

            Cart cart = cartRepository.findByUserId(userId);
            if (cart == null) {
                cart = Cart.builder().user(user).items(new ArrayList<>()).build();
            } else if (cart.getItems() == null) {
                cart.setItems(new ArrayList<>());
            }

            CartItem existingItem = cart.getItems().stream()
                    .filter(i -> i.getProduct().getId().equals(productId))
                    .findFirst()
                    .orElse(null);

            if (existingItem != null) {
                existingItem.setQuantity(existingItem.getQuantity() + quantity);
            } else {
                CartItem item = CartItem.builder()
                        .cart(cart)
                        .product(product)
                        .quantity(quantity)
                        .build();
                cart.getItems().add(item);
            }

            Cart saved = cartRepository.save(cart);
            return CartMapper.toDto(saved);
        }

        @Override
        public CartDto removeFromCart(Long userId, Long productId) {
            Cart cart = cartRepository.findByUserId(userId);
            if (cart == null || cart.getItems() == null) {
                throw new RuntimeException("Cart not found or empty for user id: " + userId);
            }

            cart.getItems().removeIf(i -> i.getProduct().getId().equals(productId));
            Cart saved = cartRepository.save(cart);
            return CartMapper.toDto(saved);
        }

        @Override
        public void clearCart(Long userId) {
            Cart cart = cartRepository.findByUserId(userId);
            if (cart != null && cart.getItems() != null) {
                cart.getItems().clear();
                cartRepository.save(cart);
            }
        }

        @Override
    public List<CartDto> getAllCarts() {
        return cartRepository.findAll().stream()
                .map(CartMapper::toDto)
                .collect(Collectors.toList());
    }

    }
