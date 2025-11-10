package com.example.NguyenHuynhThuHien_java.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BannerDto {

    private Long id;

    @NotBlank(message = "Tiêu đề banner không được để trống")
    @Size(max = 200, message = "Tiêu đề tối đa 200 ký tự")
    private String title;

    private String imageUrl;

    @Size(max = 500, message = "Link tối đa 500 ký tự")
    private String link;

    public BannerDto() {}

    public BannerDto(Long id, String title, String imageUrl, String link) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.link = link;
    }

    // getter & setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}
