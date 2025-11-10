package com.example.NguyenHuynhThuHien_java.config;

import java.nio.file.Path;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${uploads.path:uploads}")
    private String uploadsPath;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // áp dụng cho tất cả endpoint /api/**
                .allowedOrigins("http://localhost:5173") // frontend React
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")// cho phép tất cả header
                .exposedHeaders("Authorization") // nếu bạn dùng header Authorization
                .allowCredentials(true); // cho phép gửi cookies nếu cần
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path uploadDir = Path.of(uploadsPath).toAbsolutePath().normalize();// Đường dẫn tuyệt đối đến thư mục uploads
        String resourceLocation = "file:" + uploadDir.toString() + "/";// Định nghĩa vị trí tài nguyên
        registry.addResourceHandler("/images/**")// Định nghĩa endpoint cho hình ảnh
                .addResourceLocations(resourceLocation);// Liên kết với vị trí tài nguyên
    }
}
