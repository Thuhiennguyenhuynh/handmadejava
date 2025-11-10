package com.example.NguyenHuynhThuHien_java.service;

import com.example.NguyenHuynhThuHien_java.dto.PostDto;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

public interface PostService {

    PostDto addPost(PostDto postDto, MultipartFile imageFile) throws IOException;

    PostDto updatePost(Long id, PostDto postDto, MultipartFile imageFile) throws IOException;

    void deletePost(Long id);

    PostDto getPostById(Long id);

    List<PostDto> getAllPosts();

    List<PostDto> getLatestPosts();
}
