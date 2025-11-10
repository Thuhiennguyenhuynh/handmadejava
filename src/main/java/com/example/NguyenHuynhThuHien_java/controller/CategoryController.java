    package com.example.NguyenHuynhThuHien_java.controller;

    import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.PutMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RequestParam;
    import org.springframework.web.bind.annotation.RestController;

    import com.example.NguyenHuynhThuHien_java.dto.CategoryDto;
    import com.example.NguyenHuynhThuHien_java.service.CategoryService;
    import jakarta.validation.Valid;
    

    // @RestController
    // @RequestMapping("/api/categories")
    // public class CategoryController {

    //     private final CategoryService categoryService;

    //     public CategoryController(CategoryService categoryService) {
    //         this.categoryService = categoryService;
    //     }

    //     @GetMapping("/{id}")
    // public CategoryDto getCategory(@PathVariable Long id) {
    //     return categoryService.getCategoryById(id);
    // }

    // @PostMapping
    // @PreAuthorize("hasRole('ADMIN')")
    // public CategoryDto addCategory(@RequestBody CategoryDto categoryDto) {
    //     return categoryService.addCategory(categoryDto);
    // }

    // @PutMapping("/{id}")
    // @PreAuthorize("hasRole('ADMIN')")
    // public CategoryDto updateCategory(@PathVariable Long id, @RequestBody CategoryDto categoryDto) {
    //     return categoryService.updateCategory(id, categoryDto);
    // }
    // @DeleteMapping("/{id}")
    // @PreAuthorize("hasRole('ADMIN')")
    // public String deleteCategory(@PathVariable Long id) {
    //     categoryService.deleteCategory(id);
    //     return "Category has been deleted!";
    // }

    //     @GetMapping
    //     public List<CategoryDto> getAllCategories() {
    //         return categoryService.getAllCategories();
    //     }

    //     @GetMapping("/search")
        
    //     public List<CategoryDto> searchCategories(@RequestParam String keyword) {
    //         return categoryService.searchByName(keyword);
    //     }
    // }

    @RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/{id}")
    public CategoryDto getCategory(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CategoryDto addCategory(@Valid @RequestBody CategoryDto categoryDto) {
        return categoryService.addCategory(categoryDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public CategoryDto updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryDto categoryDto) {
        return categoryService.updateCategory(id, categoryDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "Category has been deleted!";
    }

    @GetMapping
    public List<CategoryDto> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/search")
    public List<CategoryDto> searchCategories(@RequestParam String keyword) {
        return categoryService.searchByName(keyword);
    }
}