package com.example.NguyenHuynhThuHien_java.mapper;

import com.example.NguyenHuynhThuHien_java.dto.BannerDto;
import com.example.NguyenHuynhThuHien_java.entity.Banner;

public class BannerMapper {

    public static BannerDto toDto(Banner banner) {
        if (banner == null) return null;
        return new BannerDto(
            banner.getId(),
            banner.getTitle(),
            banner.getImageUrl(),
            banner.getLink()
        );
    }

    public static Banner toEntity(BannerDto dto) {
        if (dto == null) return null;
        Banner banner = new Banner();
        banner.setId(dto.getId());
        banner.setTitle(dto.getTitle());
        banner.setImageUrl(dto.getImageUrl());
        banner.setLink(dto.getLink());
        return banner;
    }
}
