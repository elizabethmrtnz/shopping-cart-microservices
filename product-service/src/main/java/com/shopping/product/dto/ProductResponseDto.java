package com.shopping.product.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {

    private Long id;
    private String title;
    private String description;
    private String category;
    private String image;
    private BigDecimal price;
    private Rating rating;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Rating {
        private Double rate;
        private Integer count;
    }
}
