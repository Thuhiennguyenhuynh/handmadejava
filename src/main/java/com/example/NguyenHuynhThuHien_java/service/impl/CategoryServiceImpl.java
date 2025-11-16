package com.example.NguyenHuynhThuHien_java.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.NguyenHuynhThuHien_java.dto.CategoryDto;
import com.example.NguyenHuynhThuHien_java.entity.Category;
import com.example.NguyenHuynhThuHien_java.mapper.CategoryMapper;
import com.example.NguyenHuynhThuHien_java.repository.CategoryRepository;
import com.example.NguyenHuynhThuHien_java.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;

    public CategoryServiceImpl(CategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        return repository.findAll()
                .stream()
                .map(CategoryMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return CategoryMapper.toDto(category);
    }

    @Override
    public CategoryDto addCategory(CategoryDto dto) {
        Category category = CategoryMapper.toEntity(dto);
        repository.save(category);
        return CategoryMapper.toDto(category);
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto dto) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        repository.save(category);
        return CategoryMapper.toDto(category);
    }

    @Override
    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<CategoryDto> searchByName(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(CategoryMapper::toDto)
                .collect(Collectors.toList());
    }
}
