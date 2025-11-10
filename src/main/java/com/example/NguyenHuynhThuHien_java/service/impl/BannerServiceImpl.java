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
import com.example.NguyenHuynhThuHien_java.dto.BannerDto;
import com.example.NguyenHuynhThuHien_java.entity.Banner;
import com.example.NguyenHuynhThuHien_java.exception.ResourceNotFoundException;
import com.example.NguyenHuynhThuHien_java.mapper.BannerMapper;
import com.example.NguyenHuynhThuHien_java.repository.BannerRepository;
import com.example.NguyenHuynhThuHien_java.service.BannerService;

@Service
@Transactional
public class BannerServiceImpl implements BannerService {

    private final BannerRepository bannerRepository;

    @Autowired
    private Cloudinary cloudinary;

    public BannerServiceImpl(BannerRepository bannerRepository) {
        this.bannerRepository = bannerRepository;
    }

    private String uploadToCloudinary(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;

        var uploaded = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap("folder", "banners")
        );

        return uploaded.get("secure_url").toString();
    }

    @Override
    public BannerDto addBanner(BannerDto dto, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            dto.setImageUrl(uploadToCloudinary(imageFile));
        }

        Banner banner = BannerMapper.toEntity(dto);
        Banner saved = bannerRepository.save(banner);
        return BannerMapper.toDto(saved);
    }

    @Override
    public BannerDto updateBanner(Long id, BannerDto dto, MultipartFile imageFile) throws IOException {
        Banner existing = bannerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Banner not found with id: " + id));

        existing.setTitle(dto.getTitle());
        existing.setLink(dto.getLink());

        if (imageFile != null && !imageFile.isEmpty()) {
            existing.setImageUrl(uploadToCloudinary(imageFile));
        }

        return BannerMapper.toDto(bannerRepository.save(existing));
    }

    @Override
    public void deleteBanner(Long id) {
        if (!bannerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Banner not found with id: " + id);
        }
        bannerRepository.deleteById(id);
    }

    @Override
    public List<BannerDto> getAllBanners() {
        return bannerRepository.findAll()
                .stream()
                .map(BannerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BannerDto getBannerById(Long id) {
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Banner not found with id: " + id));
        return BannerMapper.toDto(banner);
    }
}
