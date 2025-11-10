package com.example.NguyenHuynhThuHien_java.mapper;

import com.example.NguyenHuynhThuHien_java.dto.PostDto;
import com.example.NguyenHuynhThuHien_java.entity.Post;

public class PostMapper {

    public static PostDto toDto(Post post) {
        if (post == null) return null;

        return PostDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .imageUrl(post.getImageUrl())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .build();
    }

    public static Post toEntity(PostDto dto) {
        if (dto == null) return null;

        return Post.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .content(dto.getContent())
                .imageUrl(dto.getImageUrl())
                .build();
    }
}
