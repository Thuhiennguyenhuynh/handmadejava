// package com.example.NguyenHuynhThuHien_java.mapper;

// import com.example.NguyenHuynhThuHien_java.dto.CategoryDto;
// import com.example.NguyenHuynhThuHien_java.entity.Category;

// public class CategoryMapper {

//     public static CategoryDto toDto(Category category) {
//         if (category == null) return null;
//         return new CategoryDto(category.getId(), category.getName());
//     }

//     public static Category toEntity(CategoryDto dto) {
//         if (dto == null) return null;
//         Category category = new Category();
//         category.setId(dto.getId());
//         category.setName(dto.getName());
//         return category;
//     }
// }



package com.example.NguyenHuynhThuHien_java.mapper;

import com.example.NguyenHuynhThuHien_java.dto.CategoryDto;
import com.example.NguyenHuynhThuHien_java.entity.Category;


public class CategoryMapper {

    public static CategoryDto toDto(Category category) {
        if (category == null) return null;

        CategoryDto dto = new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        if (category.getCreatedAt() != null) dto.setCreatedAt(category.getCreatedAt());
        if (category.getUpdatedAt() != null) dto.setUpdatedAt(category.getUpdatedAt());
        return dto;
    }

    public static Category toEntity(CategoryDto dto) {
        if (dto == null) return null;

        Category category = new Category();
        category.setId(dto.getId());
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        // createdAt & updatedAt sẽ được Hibernate tự động quản lý
        return category;
    }
}
