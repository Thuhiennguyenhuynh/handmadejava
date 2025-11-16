package com.example.NguyenHuynhThuHien_java.controller;

import com.example.NguyenHuynhThuHien_java.dto.PostDto;
import com.example.NguyenHuynhThuHien_java.service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    // Tạo bài viết mới
    @PostMapping
    public ResponseEntity<PostDto> createPost(
            @RequestPart("post") PostDto postDto,
            @RequestPart(value = "image", required = false) MultipartFile imageFile
    ) throws IOException {
        PostDto created = postService.addPost(postDto, imageFile);
        return ResponseEntity.ok(created);
    }

    // Cập nhật bài viết
    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(
            @PathVariable Long id,
            @RequestPart("post") PostDto postDto,
            @RequestPart(value = "image", required = false) MultipartFile imageFile
    ) throws IOException {
        PostDto updated = postService.updatePost(id, postDto, imageFile);
        return ResponseEntity.ok(updated);
    }

    // Xóa bài viết
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    // Lấy tất cả bài viết
    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts() {
        List<PostDto> posts = postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    // Lấy bài viết theo id
    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Long id) {
        PostDto post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    // Lấy 10 bài viết mới nhất
    @GetMapping("/latest")
    public ResponseEntity<List<PostDto>> getLatestPosts() {
        List<PostDto> latest = postService.getLatestPosts();
        return ResponseEntity.ok(latest);
    }

    
}
