package com.example.NguyenHuynhThuHien_java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.NguyenHuynhThuHien_java.entity.Post;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    boolean existsByTitle(String title);
    List<Post> findTop10ByOrderByCreatedAtDesc();
}
