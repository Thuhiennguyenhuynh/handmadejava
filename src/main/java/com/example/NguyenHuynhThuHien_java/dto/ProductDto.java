package com.example.NguyenHuynhThuHien_java.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {

    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 100, message = "Tên sản phẩm tối đa 100 ký tự")
    private String name;

    @NotBlank(message = "Mô tả sản phẩm không được để trống")
    @Size(max = 500, message = "Mô tả tối đa 500 ký tự")
    private String description;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Positive(message = "Giá sản phẩm phải lớn hơn 0")
    private Double price;

    private Double discount; // Thêm discount

    private Double finalPrice; // Giá sau khi giảm

    @NotBlank(message = "Số lượng không được để trống")
    @Pattern(regexp = "\\d+", message = "Số lượng phải là số nguyên")
    private String quantity;

    private Long categoryId;
    private String categoryName; // Thêm tên danh mục
    private String imageUrl;
}




// package com.example.NguyenHuynhThuHien_java.dto;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class ProductDto {
//     private Long id;
//     private String name;
//     private String description;
//     private Double price;
//     private String quantity;
//     private Long categoryId;
//      private String imageUrl;
// }
