package com.example.NguyenHuynhThuHien_java.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.NguyenHuynhThuHien_java.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search products by name (without fetch join, avoid 500)
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> findByNameContainingIgnoreCase(@Param("keyword") String keyword);

    List<Product> findByCategoryId(Long categoryId);

    // latest products
    List<Product> findTop10ByOrderByCreatedAtDesc();

    // paged by category
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

    // related products - top 10 in same category excluding current
    List<Product> findTop10ByCategoryIdAndIdNot(Long categoryId, Long id);
}
