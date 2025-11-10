package com.example.NguyenHuynhThuHien_java.service;

import java.util.List;

import com.example.NguyenHuynhThuHien_java.dto.CategoryDto;

public interface CategoryService {
    List<CategoryDto> getAllCategories();
    CategoryDto getCategoryById(Long id);
    CategoryDto addCategory(CategoryDto dto);
    CategoryDto updateCategory(Long id, CategoryDto dto);
    void deleteCategory(Long id);
    List<CategoryDto> searchByName(String keyword);
}
