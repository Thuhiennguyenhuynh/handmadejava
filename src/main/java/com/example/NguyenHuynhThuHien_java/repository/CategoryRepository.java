package com.example.NguyenHuynhThuHien_java.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.NguyenHuynhThuHien_java.entity.Category;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Tùy chọn: thêm các phương thức tìm kiếm nếu cần
    List<Category> findByNameContainingIgnoreCase(String keyword);
}
