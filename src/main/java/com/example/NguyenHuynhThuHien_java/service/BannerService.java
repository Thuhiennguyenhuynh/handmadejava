package com.example.NguyenHuynhThuHien_java.service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.example.NguyenHuynhThuHien_java.dto.BannerDto;

public interface BannerService {
    BannerDto addBanner(BannerDto dto, MultipartFile imageFile) throws Exception;
    BannerDto updateBanner(Long id, BannerDto dto, MultipartFile imageFile) throws Exception;
    void deleteBanner(Long id);
    List<BannerDto> getAllBanners();
    BannerDto getBannerById(Long id);
}
