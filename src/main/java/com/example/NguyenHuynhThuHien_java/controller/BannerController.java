package com.example.NguyenHuynhThuHien_java.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.NguyenHuynhThuHien_java.dto.BannerDto;
import com.example.NguyenHuynhThuHien_java.service.BannerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/banners")
public class BannerController {

    private final BannerService bannerService;

    public BannerController(BannerService bannerService) {
        this.bannerService = bannerService;
    }

    @GetMapping
    public List<BannerDto> getAll() {
        return bannerService.getAllBanners();
    }

    @GetMapping("/{id}")
    public BannerDto getById(@PathVariable Long id) {
        return bannerService.getBannerById(id);
    }

  @PostMapping
@PreAuthorize("hasRole('ADMIN')")
public BannerDto add(
        @Valid @RequestPart("data") BannerDto dto,
        @RequestPart(value = "image", required = false) MultipartFile imageFile
) throws Exception {
    return bannerService.addBanner(dto, imageFile);
}


@PutMapping("/{id}")
@PreAuthorize("hasRole('ADMIN')")
public BannerDto update(
        @PathVariable Long id,
        @Valid @RequestPart("data") BannerDto dto,
        @RequestPart(value = "image", required = false) MultipartFile imageFile
) throws Exception {
    return bannerService.updateBanner(id, dto, imageFile);
}


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        bannerService.deleteBanner(id);
        return "Banner deleted!";
    }
}
