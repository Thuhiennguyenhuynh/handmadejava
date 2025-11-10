package com.example.NguyenHuynhThuHien_java.service.impl;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.NguyenHuynhThuHien_java.dto.PostDto;
import com.example.NguyenHuynhThuHien_java.entity.Post;
import com.example.NguyenHuynhThuHien_java.exception.ResourceNotFoundException;
import com.example.NguyenHuynhThuHien_java.mapper.PostMapper;
import com.example.NguyenHuynhThuHien_java.repository.PostRepository;
import com.example.NguyenHuynhThuHien_java.service.PostService;

@Service
@Transactional
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;

    @Autowired
    private Cloudinary cloudinary;

    public PostServiceImpl(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Upload ảnh lên Cloudinary
    private String uploadToCloudinary(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;

        var uploaded = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap("folder", "posts")
        );

        return uploaded.get("secure_url").toString();
    }

    @Override
    public PostDto addPost(PostDto postDto, MultipartFile imageFile) throws IOException {
        if (postRepository.existsByTitle(postDto.getTitle())) {
            throw new RuntimeException("Tiêu đề bài viết đã tồn tại!");
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            postDto.setImageUrl(uploadToCloudinary(imageFile));
        }

        Post saved = postRepository.save(PostMapper.toEntity(postDto));
        return PostMapper.toDto(saved);
    }

    @Override
    public PostDto updatePost(Long id, PostDto postDto, MultipartFile imageFile) throws IOException {
        Post existing = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));

        existing.setTitle(postDto.getTitle());
        existing.setContent(postDto.getContent());

        if (imageFile != null && !imageFile.isEmpty()) {
            existing.setImageUrl(uploadToCloudinary(imageFile));
        }

        return PostMapper.toDto(postRepository.save(existing));
    }

    @Override
    public void deletePost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new ResourceNotFoundException("Post not found with id: " + id);
        }
        postRepository.deleteById(id);
    }

    @Override
    public PostDto getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        return PostMapper.toDto(post);
    }

    @Override
    public List<PostDto> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(PostMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PostDto> getLatestPosts() {
        return postRepository.findTop10ByOrderByCreatedAtDesc()
                .stream()
                .map(PostMapper::toDto)
                .collect(Collectors.toList());
    }
}
